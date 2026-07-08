package com.feruxiuvenis.wastedlands.block.custom;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class SlowingBlock extends Block {

    private final float slowFactor; // 1.0 = no slow, 0.3 = 70% slower

    public SlowingBlock(BlockBehaviour.Properties properties, float slowFactor) {
        super(properties);
        this.slowFactor = slowFactor;
    }

    @Override
    public void stepOn(@NotNull Level level, @NotNull net.minecraft.core.BlockPos pos,
                       @NotNull net.minecraft.world.level.block.state.BlockState state,
                       @NotNull Entity entity) {
        if (entity instanceof LivingEntity living) {
            Vec3 movement = living.getDeltaMovement();

            // Only slow horizontal movement, leave vertical (gravity/jumping) untouched
            living.setDeltaMovement(
                    movement.x * slowFactor,
                    movement.y * slowFactor,
                    movement.z * slowFactor
            );
        }
        super.stepOn(level, pos, state, entity);
    }
}