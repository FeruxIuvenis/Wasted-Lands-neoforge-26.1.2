//package com.feruxiuvenis.wastedlands.entity;
//
//import com.feruxiuvenis.wastedlands.effect.ModEffects;
//import com.feruxiuvenis.wastedlands.entity.ModEntities;
//import com.feruxiuvenis.wastedlands.item.ModItems;
//import com.feruxiuvenis.wastedlands.util.ExplosionEffectUtil;
//
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.world.damagesource.DamageSource;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.phys.EntityHitResult;
//import net.minecraft.world.phys.HitResult;
//
//public class TabescenceProjectile extends ThrowableItemProjectile {
//
//    private static final float EXPLOSION_RADIUS = 4.0F;
//    private static final float EFFECT_RADIUS = 2.0F;
//    private static final float DIRECT_HIT_DAMAGE = 6.0F;
//    private static final int EFFECT_DURATION_TICKS = 200; // 10s
//    private static final int EFFECT_AMPLIFIER = 0;
//
//    Entity
//
//    public TabescenceProjectile(EntityType<? extends TabescenceProjectile> type, Level level) {
//        super(type, level);
//    }
//
//    public TabescenceProjectile(EntityType<? extends TabescenceProjectile> type, LivingEntity shooter, Level level) {
//        super(type, shooter, level);
//    }
//
//    public TabescenceProjectile(EntityType<? extends TabescenceProjectile> type, double x, double y, double z, Level level) {
//        super(type, x, y, z, level);
//    }
//
//    @Override
//    protected Item getDefaultItem() {
//        // Item used purely for the spinning-icon renderer (like snowball/ender pearl).
//        // You can point this at the wand itself, or make a dedicated cosmetic item.
//        return ModItems.TabescenceWand.get();
//    }
//
//    @Override
//    protected void onHitEntity(EntityHitResult result) {
//        super.onHitEntity(result);
//
//        if (!this.level().isClientSide() && result.getEntity() instanceof LivingEntity living) {
//            DamageSource source = this.damageSources().thrown(this, this.getOwner());
//            living.hurt(source, DIRECT_HIT_DAMAGE);
//        }
//    }
//
//    @Override
//    protected void onHit(HitResult result) {
//        // Runs AFTER onHitEntity/onHitBlock, and fires regardless of what was hit.
//        super.onHit(result);
//
//        if (this.level() instanceof ServerLevel serverLevel) {
//            ExplosionEffectUtil.trigger(
//                    serverLevel,
//                    this.position(),
//                    this.getOwner(),
//                    EXPLOSION_RADIUS,
//                    Level.ExplosionInteraction.NONE,
//                    EFFECT_RADIUS,
//                    ModEffects.WASTE_EFFECT,
//                    EFFECT_DURATION_TICKS,
//                    EFFECT_AMPLIFIER
//            );
//            this.discard();
//        }
//    }
//}