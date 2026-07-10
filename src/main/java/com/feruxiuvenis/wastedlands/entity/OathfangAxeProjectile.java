package com.feruxiuvenis.wastedlands.entity;

import com.feruxiuvenis.wastedlands.tool.ModTools;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;

import java.util.HashSet;
import java.util.Set;

/**
 * Flies out like a thrown weapon (gravity-affected, damages what it hits, like
 * AbstractArrow/Trident), then always switches into "returning" mode - either
 * once it has traveled past MAX_THROW_DISTANCE, or immediately after it hits
 * a block or entity - and homes back in on the thrower until it's picked back
 * up into their inventory.
 */
public class OathfangAxeProjectile extends AbstractArrow implements ItemSupplier {

    private static final EntityDataAccessor<Boolean> DATA_RETURNING =
            SynchedEntityData.defineId(OathfangAxeProjectile.class, EntityDataSerializers.BOOLEAN);

    private static final double MAX_THROW_DISTANCE = 24.0D;
    private static final double MAX_THROW_DISTANCE_SQR = MAX_THROW_DISTANCE * MAX_THROW_DISTANCE;
    private static final double PICKUP_DISTANCE_SQR = 2.0D * 2.0D;
    private static final float THROW_DAMAGE = 12.0F;

    private ItemStack axeStack = new ItemStack(ModTools.OathfangAxe.get());
    private Vec3 throwOrigin = Vec3.ZERO;
    private boolean hasDealtDamage = false;

    // Entities already damaged during the RETURN leg specifically, so a mob that
    // was hit on the way out can still be hit again on the way back, but a slow
    // multi-tick overlap during the return sweep doesn't machine-gun damage into
    // it every single tick.
    private final Set<Integer> returnHitEntityIds = new HashSet<>();

    // Required no-arg-style constructor for EntityType creation (spawn packets, etc.)
    public OathfangAxeProjectile(EntityType<? extends OathfangAxeProjectile> type, Level level) {
        super(type, level);
    }

    // Constructor used when actually throwing the axe.
    public OathfangAxeProjectile(EntityType<? extends OathfangAxeProjectile> type, LivingEntity owner,
                                 Level level, ItemStack stack) {
        super(type, owner, level, stack, null);
        this.axeStack = stack.copy();
        this.throwOrigin = owner.position();
        this.setNoGravity(false);
    }

    /**
     * AbstractArrow's own damage plumbing (Tool/Weapon data components, enchantments,
     * etc.) is meant for arrows fired from bows, not thrown melee weapons, so we track
     * our own flat damage value instead of relying on getBaseDamage()/setBaseDamage(),
     * which aren't exposed as overridable public API here.
     */
    private float getThrowDamage() {
        return THROW_DAMAGE;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_RETURNING, false);
    }

    private boolean isReturning() {
        return this.entityData.get(DATA_RETURNING);
    }

    private void setReturning(boolean returning) {
        this.entityData.set(DATA_RETURNING, returning);
        if (returning) {
            // Stop it embedding in a block or losing speed to friction once it turns back.
            this.setNoPhysics(true);
        }
    }

    @Override
    public void tick() {
        Entity owner = this.getOwner();

        if (this.isReturning()) {
            if (owner == null || !owner.isAlive()) {
                // Nobody to return to (owner logged off/died) - just drop and behave normally.
                this.setReturning(false);
                this.setNoPhysics(false);
            } else {
                Vec3 toOwner = owner.getEyePosition().subtract(this.position());
                double distSqr = toOwner.lengthSqr();

                if (distSqr < PICKUP_DISTANCE_SQR) {
                    if (owner instanceof Player player && !this.level().isClientSide()) {
                        returnToOwner(player);
                    }
                    this.discard();
                    return;
                }

                Vec3 fromPos = this.position();

                // Accelerate toward the owner, capping top speed so it doesn't teleport-snap.
                Vec3 homing = toOwner.normalize().scale(Math.min(1.5D, 0.2D + distSqr * 0.002D));
                this.setDeltaMovement(this.getDeltaMovement().scale(0.8D).add(homing.scale(0.4D)));
                this.setPos(this.position().add(this.getDeltaMovement()));
                this.level().addParticle(ParticleTypes.CRIT,
                        this.getX(), this.getY(), this.getZ(), 0, 0, 0);

                // We skip super.tick() below for the whole return leg, which means
                // AbstractArrow's own raytrace-based hit detection (the thing that
                // normally calls onHitEntity) never runs while homing back - so mobs
                // just get walked/flown through with no damage. Do our own manual
                // overlap check to cover the ground we just swept through this tick.
                if (!this.level().isClientSide()) {
                    checkReturnHits(fromPos, owner);
                }
                return; // skip AbstractArrow's normal flight/gravity/stuck-in-block logic
            }
        } else if (!this.level().isClientSide() && !this.onGround()
                && this.position().distanceToSqr(throwOrigin) > MAX_THROW_DISTANCE_SQR) {
            // Server-only: throwOrigin is never populated on the client (it comes from
            // the throw-time constructor, which spawn packets don't use - the client
            // always builds this entity via the bare (EntityType, Level) constructor).
            // Deciding this on the client would compare against Vec3.ZERO instead of the
            // real throw point, triggering an early false "return" the instant the entity
            // spawns anywhere far from the world origin.
            this.setReturning(true);
        }

        super.tick();
    }

    /**
     * Manual hit-check for the return leg. Sweeps the box the projectile moved
     * through this tick (not just its current position) so a fast-moving axe
     * can't skip over a thin target between two ticks.
     */
    private void checkReturnHits(Vec3 fromPos, Entity owner) {
        AABB sweep = new AABB(fromPos, this.position()).inflate(0.5D);
        for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class, sweep,
                e -> e.isAlive() && e != owner && !returnHitEntityIds.contains(e.getId()))) {
            // Bypass vanilla's ~10-tick hit-invulnerability window. Without this, a mob
            // that was already damaged on the outbound leg (or standing near enough that
            // both legs pass it within ~0.5s) just silently ignores the return hit even
            // though hurt() still runs - this is the exact mechanic behind "hit #1 lands,
            // hit #2 doesn't" (see LivingEntity#hurt's invulnerableTime check).
            target.invulnerableTime = 0;

            DamageSource source = this.damageSources().thrown(this, this.getOwner());
            target.hurt(source, this.getThrowDamage());
            returnHitEntityIds.add(target.getId());
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.PLAYER_ATTACK_CRIT, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.level().isClientSide()) {
            return; // let the server decide when to flip into returning mode
        }
        if (!hasDealtDamage) {
            Entity target = result.getEntity();
            DamageSource source = this.damageSources().thrown(this, this.getOwner());
            target.hurt(source, this.getThrowDamage());
            hasDealtDamage = true;
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.PLAYER_ATTACK_CRIT, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        this.setReturning(true);
    }

    @Override
    protected void onHitBlock(net.minecraft.world.phys.BlockHitResult result) {
        // Don't call super's "stick in the block like an arrow" behavior - it should
        // bounce off and come back instead. Server-only, same reasoning as above.
        if (!this.level().isClientSide()) {
            this.setReturning(true);
        }
    }

    @Override
    protected void onHit(HitResult result) {
        // Route both block and entity hits through our own handlers above instead of
        // letting AbstractArrow embed the entity in a block.
        HitResult.Type type = result.getType();
        if (type == HitResult.Type.ENTITY) {
            this.onHitEntity((EntityHitResult) result);
        } else if (type == HitResult.Type.BLOCK) {
            this.onHitBlock((net.minecraft.world.phys.BlockHitResult) result);
        }
    }

    private void returnToOwner(Player player) {
        ItemStack returned = this.axeStack.copy();
        if (!player.getInventory().add(returned)) {
            player.drop(returned, false);
        }
        this.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.5F, 1.2F);
    }

    @Override
    public ItemStack getItem() {
        return this.axeStack;
    }

    @Override
    protected ItemStack getPickupItem() {
        // Fallback only: normal manual pickup off the ground, in case it ever lands
        // (e.g. owner died mid-flight). The homing return path above is the main path.
        return this.axeStack.copy();
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return null;
    }

    @Override
    public boolean isNoPhysics() {
        return this.isReturning() || super.isNoPhysics();
    }
}