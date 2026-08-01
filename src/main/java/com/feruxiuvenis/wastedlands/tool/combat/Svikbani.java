package com.feruxiuvenis.wastedlands.tool.combat;

import com.feruxiuvenis.wastedlands.WastedLands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ToolMaterial;

public class Svikbani extends ModSpear {

    private static final float WASTED_DAMAGE_PERCENT = 0.40f;
    private static final float MIN_DAMAGE = 2.0f;

    private final ToolMaterial toolMaterial;

    public Svikbani(ToolMaterial toolMaterial, Properties properties) {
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
        ServerLevel serverLevel = (ServerLevel) player.level();

        float percentDamage = target.getHealth() * WASTED_DAMAGE_PERCENT;
        float dmg = Math.max(percentDamage, MIN_DAMAGE);

        target.hurtServer(serverLevel, source, dmg);
        WastedLands.LOGGER.info("isWasted=true, dealt {} damage ({} hearts)", dmg, dmg / 2.0f);
    }
}