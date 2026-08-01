//package com.feruxiuvenis.wastedlands.entity.mobs;
//
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//
//import java.util.Set;
//
//public final class WastedMobs {
//
//    // Reference vanilla entity types directly using EntityType.<TYPE>
//    public static final Set<EntityType<?>> WASTED_MOB_TYPES = Set.of(
//            EntityType.ZOMBIE,
//            EntityType.SKELETON
//    );
//
//    private WastedMobs() {}
//
//    public static boolean isWastedMob(Entity target) {
//        return WASTED_MOB_TYPES.contains(target.getType());
//    }
//}