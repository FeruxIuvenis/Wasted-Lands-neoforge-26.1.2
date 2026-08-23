package com.feruxiuvenis.wastedlands.entity;

import com.feruxiuvenis.wastedlands.WastedLands;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister.Entities ENTITY_TYPES =
            DeferredRegister.createEntities(WastedLands.MODID);

    public static final Supplier<EntityType<OathfangAxeProjectile>> OATHFANG_AXE_PROJECTILE =
            ENTITY_TYPES.registerEntityType(
                    "oathfang_axe_projectile",
                    OathfangAxeProjectile::new,
                    MobCategory.MISC,
                    builder -> builder.sized(0.5F, 0.5F)
                            .clientTrackingRange(4)
                            .updateInterval(20));

//    public static final Supplier<EntityType<TabescenceProjectile>> TABESCENCE_PROJECTILE =
//            ENTITY_TYPES.registerEntityType(
//                    "tabescence_projectile",
//                    (type, level) -> new TabescenceProjectile(type, level),
//                    MobCategory.MISC,
//                    builder -> builder
//                            .sized(0.25f, 0.25f)
//                            .clientTrackingRange(4)
//                            .updateInterval(10)
//            );
}