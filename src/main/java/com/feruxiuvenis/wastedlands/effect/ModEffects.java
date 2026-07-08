package com.feruxiuvenis.wastedlands.effect;

import com.feruxiuvenis.wastedlands.WastedLands;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    // Create the deferred register for Mob Effects
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, WastedLands.MODID);

    // Register your specific custom effect
    public static final Holder<MobEffect> WasteEffect = MOB_EFFECTS.register("wasted_effect",
            () -> new WasteEffect(MobEffectCategory.HARMFUL, 0x200336));

    // Call this in your main Mod constructor
    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}