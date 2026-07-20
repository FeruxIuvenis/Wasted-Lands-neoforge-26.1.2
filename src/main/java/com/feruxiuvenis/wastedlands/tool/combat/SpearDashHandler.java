package com.feruxiuvenis.wastedlands.tool.combat;

import com.feruxiuvenis.wastedlands.item.ModAttachments;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class SpearDashHandler {

    /** Blocks moved per tick while dashing (~40 blocks/sec). Tune to taste. */
    private static final double STEP_PER_TICK = 2.0;

    private SpearDashHandler() {}

    @SubscribeEvent
    public static void onPlayerPreTick(PlayerTickEvent.Pre event) {
        Player player = event.getEntity();
        if (player.level().isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        SpearDashState dash = player.getData(ModAttachments.SPEAR_DASH.get());
        if (!dash.active) {
            return;
        }
        if (dash.sourceItem == null || dash.remainingDistance <= 0.0) {
            endDash(dash);
            return;
        }

        double step = Math.min(STEP_PER_TICK, dash.remainingDistance);
        Vec3 velocity = dash.direction.scale(step);

        // Swept box for this tick's movement - anything living inside it gets pierced.
        AABB sweep = player.getBoundingBox().expandTowards(velocity).inflate(0.3);
        for (Entity target : player.level().getEntities(player, sweep,
                e -> e instanceof LivingEntity le && le.isAlive() && !dash.hitEntityIds.contains(e.getId()))) {
            dash.hitEntityIds.add(target.getId());
            dash.sourceItem.onPierceEntity(serverPlayer, (LivingEntity) target, dash.chargeRatio);
        }

        player.setDeltaMovement(velocity);
        serverPlayer.connection.send(new ClientboundSetEntityMotionPacket(player));

        dash.remainingDistance -= step;
        if (player.horizontalCollision) {
            // Ran into a wall - stop instead of grinding against it.
            endDash(dash);
        }
    }

    private static void endDash(SpearDashState dash) {
        dash.active = false;
        dash.remainingDistance = 0.0;
        dash.hitEntityIds.clear();
    }
}