package com.feruxiuvenis.wastedlands.tool.combat;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ToolMaterial;

public class Hreinbani extends ModSpear {

    private static final float WASTED_DAMAGE = 40.0f;          // 20 hearts
    private static final float HEAL_PER_SECOND_CHARGED = 3.0f; // 1.5 hearts per full second

    private final ToolMaterial toolMaterial;

    public Hreinbani(ToolMaterial toolMaterial, Properties properties) {
        super(properties);
        this.toolMaterial = toolMaterial;
    }

    @Override
    public void onPierceEntity(ServerPlayer player, LivingEntity target, float chargeRatio) {
        if (!checkEntityType(target)) {
            super.onPierceEntity(player, target, chargeRatio);
            return;
        }

        DamageSource source = player.damageSources().playerAttack(player);

        // Cast player.level() to ServerLevel
        ServerLevel serverLevel = (ServerLevel) player.level();
        boolean dealt = target.hurtServer(serverLevel, source, WASTED_DAMAGE);

        knockAlongDash(player, target, chargeRatio);

        if (dealt) {
            float secondsCharged = chargeRatio * (MAX_CHARGE_TICKS / 20.0f);
            player.heal(secondsCharged * HEAL_PER_SECOND_CHARGED);
        }
    }
}