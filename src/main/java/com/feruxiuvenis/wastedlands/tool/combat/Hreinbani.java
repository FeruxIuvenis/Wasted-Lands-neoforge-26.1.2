package com.feruxiuvenis.wastedlands.tool.combat;

import com.feruxiuvenis.wastedlands.WastedLands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ToolMaterial;

public class Hreinbani extends ModSpear {

    private static final float WASTED_DAMAGE = 40.0f;
    private static final float HEAL_PER_SECOND_CHARGED = 4.0f;

    private final ToolMaterial toolMaterial;

    public Hreinbani(ToolMaterial toolMaterial, Properties properties) {
        super(properties);
        this.toolMaterial = toolMaterial;
    }

    @Override
    public void onPierceEntity(ServerPlayer player, LivingEntity target, float chargeRatio) {
        boolean isWasted = checkEntityType(target);

        if (isWasted) {
            super.onPierceEntity(player, target, chargeRatio);
            WastedLands.LOGGER.info("isWasted on Hreinbani.java > onPierceEntity returns false");
            return;
        }

        DamageSource source = player.damageSources().playerAttack(player);
        ServerLevel serverLevel = (ServerLevel) player.level();
        boolean dealt = target.hurtServer(serverLevel, source, WASTED_DAMAGE);

        knockAlongDash(player, target, chargeRatio, source);

        float secondsCharged = chargeRatio * (MAX_CHARGE_TICKS / 20.0f);
        float healAmount = secondsCharged * HEAL_PER_SECOND_CHARGED;

        WastedLands.LOGGER.info(
                "Hreinbani hit {} | isWasted={} | dealt={} | chargeRatio={} | healAmount={}",
                target.getType(), isWasted, dealt, chargeRatio, healAmount
        );

        if (dealt) {
            applyHealWithOverflowAbsorption(player, healAmount);
        }
    }

    // ABSORPTION DOESN'T WORK IDK WHY
    private static void applyHealWithOverflowAbsorption(ServerPlayer player, float healAmount) {
        if (healAmount <= 0.0f) {
            return;
        }

        float missingHealth = Math.max(0.0f, player.getMaxHealth() - player.getHealth());
        float actualHeal = Math.min(healAmount, missingHealth);
        float overflow = healAmount - actualHeal;

        if (actualHeal > 0.0f) {
            player.heal(actualHeal);
        }
        if (overflow > 0.0f) {
            player.setAbsorptionAmount(player.getAbsorptionAmount() + overflow);
        }
        if(player.getMaxHealth() == player.getHealth()) {
            player.setAbsorptionAmount(player.getAbsorptionAmount() + overflow);
        }
    }
}