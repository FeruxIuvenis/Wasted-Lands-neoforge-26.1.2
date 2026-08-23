package com.feruxiuvenis.wastedlands.util;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import org.jetbrains.annotations.Nullable;
import java.util.List;

/**
 * Reusable "explosion + status effect splash" combo.
 * Not tied to any specific item/entity - call it from wherever you need
 * a boom that also lingers a MobEffect on nearby LivingEntities.
 */
public final class ExplosionEffectUtil {

    private ExplosionEffectUtil() {}

    public static void trigger(
            ServerLevel level,
            Vec3 pos,
            @Nullable Entity source,
            float explosionRadius,
            Level.ExplosionInteraction blockInteraction,
            float effectRadius,
            Holder<MobEffect> effect,
            int effectDuration,
            int effectAmplifier
    ) {
        // The explosion itself. NONE = damage/knockback only, no block breaking.
        // Swap for Level.ExplosionInteraction.TNT if you want it to actually break terrain.
        level.explode(source, pos.x(), pos.y(), pos.z(), explosionRadius, blockInteraction);

        double r = effectRadius;
        AABB area = AABB.ofSize(pos, r * 2.0, r * 2.0, r * 2.0);

        List<LivingEntity> targets = level.getEntitiesOfClass(
                LivingEntity.class,
                area,
                living -> living.distanceToSqr(pos) <= (double) (effectRadius * effectRadius)
        );

        for (LivingEntity target : targets) {
            target.addEffect(new MobEffectInstance(effect, effectDuration, effectAmplifier));
        }
    }
}