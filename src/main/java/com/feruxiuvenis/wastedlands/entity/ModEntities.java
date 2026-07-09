package com.feruxiuvenis.wastedlands.entity;

import com.feruxiuvenis.wastedlands.WastedLands;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(WastedLands.MODID);

    public static final Supplier<EntityType<ThrowableAxeProjectile>> THROWABLE_AXE =
            ENTITY_TYPES.registerEntityType(
                    "throwable_axe_projectile",
                    ThrowableAxeProjectile::new,
                    MobCategory.MISC,
                    builder -> builder.sized(0.5F, 0.5F)
                            .clientTrackingRange(4)
                            .updateInterval(20));
}