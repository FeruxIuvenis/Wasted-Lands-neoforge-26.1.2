package com.feruxiuvenis.wastedlands.effect;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class WasteEffect extends MobEffect {

    public WasteEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        if (!level.isClientSide()) {
            if (entity instanceof Player player) {
                var effectHolder = BuiltInRegistries.MOB_EFFECT.wrapAsHolder(this);
                var effectInstance = player.getEffect(effectHolder);

                if (effectInstance != null && effectInstance.getDuration() > 200) {
                    player.removeEffect(effectHolder);
                    return false;
                }

                var foodData = player.getFoodData();
                int currentFood = foodData.getFoodLevel();

                int reduction = 2 * (amplifier + 1);

                foodData.setFoodLevel(Math.max(1, currentFood - reduction));
            }
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration > 0 && duration % 40 == 0;
    }
}