package com.feruxiuvenis.wastedlands.tool.combat;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.item.ModAttachments;
import com.feruxiuvenis.wastedlands.item.ModTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public class ModSpear extends Item {

    public static final int MAX_CHARGE_TICKS = 60;
    public static final double MAX_LAUNCH_DISTANCE = 16.0;
    public static final int MIN_CHARGE_TICKS = 5;

    public ModSpear(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.SPEAR;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        onStartCharging(player);
        return InteractionResult.CONSUME;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        if (level.isClientSide() || !(entity instanceof ServerPlayer player)) {
            return false;
        }

        int ticksCharged = this.getUseDuration(stack, entity) - timeLeft;
        if (ticksCharged < MIN_CHARGE_TICKS) {
            return false;
        }

        float chargeRatio = Mth.clamp(ticksCharged / (float) MAX_CHARGE_TICKS, 0.0f, 1.0f);
        beginDash(player, chargeRatio);

        return true;
    }

    protected void onStartCharging(Player player) {
    }

    private void beginDash(ServerPlayer player, float chargeRatio) {
        SpearDashState dash = player.getData(ModAttachments.SPEAR_DASH.get());
        dash.active = true;
        dash.direction = player.getLookAngle().normalize();
        dash.remainingDistance = chargeRatio * MAX_LAUNCH_DISTANCE;
        dash.chargeRatio = chargeRatio;
        dash.sourceItem = this;
        dash.hitEntityIds.clear();
    }

    public boolean checkEntityType(Entity target) {
        return target.getType().builtInRegistryHolder().is(ModTags.Mobs.WastedMobTag);
    }

    public void onPierceEntity(ServerPlayer player, LivingEntity target, float chargeRatio) {
        float damage = Mth.lerp(chargeRatio, 4.0f, 12.0f); // 2-6 hearts, tune freely
        DamageSource source = player.damageSources().playerAttack(player);
        target.hurt(source, damage);
        knockAlongDash(player, target, chargeRatio, source);

        WastedLands.LOGGER.info("ModSpear.java > onPierceEntity");
    }

    protected void knockAlongDash(ServerPlayer player, LivingEntity target, float chargeRatio, DamageSource source) {
        target.knockback(0.4 + 0.6 * chargeRatio,
                target.getX() - player.getX(),
                target.getZ() - player.getZ(),
                source,
                0.0f);
    }
}