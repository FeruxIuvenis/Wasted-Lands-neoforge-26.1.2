package com.feruxiuvenis.wastedlands.event;

import com.feruxiuvenis.wastedlands.tool.combat.ObryianAegis;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;

@EventBusSubscriber(modid = "wastedlands")
public class ObryianAegisShieldReflectHandler {

    @SubscribeEvent
    public static void onShieldBlock(LivingShieldBlockEvent event) {
        if (!event.getBlocked()) {
            return;
        }

        LivingEntity blocker = event.getEntity();

        ItemStack activeStack = blocker.getUseItem();
        if (!(activeStack.getItem() instanceof ObryianAegis)) {
            return;
        }

        DamageSource source = event.getDamageSource();

        if (!(source.getEntity() instanceof LivingEntity attacker)) {
            return;
        }

        float reflectedAmount = event.getOriginalBlockedDamage() * ObryianAegis.REFLECT_PERCENTAGE;

        if (reflectedAmount > 0f) {
            attacker.hurt(blocker.damageSources().thorns(blocker), reflectedAmount);
        }
    }
}