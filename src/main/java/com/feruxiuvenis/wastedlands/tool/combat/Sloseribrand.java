package com.feruxiuvenis.wastedlands.tool.combat;

import com.feruxiuvenis.wastedlands.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class Sloseribrand extends Item {
    private static final Integer EffectTime = 200;

    public Sloseribrand(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (ModEffects.WasteEffect.isBound()) {
            target.addEffect(new MobEffectInstance(ModEffects.WasteEffect, EffectTime, 0));
        }

        super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        super.postHurtEnemy(stack, target, attacker);
    }
}
