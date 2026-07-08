package com.feruxiuvenis.wastedlands.tool.passive;

import com.feruxiuvenis.wastedlands.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class WastedShardDetector extends Item {
    public WastedShardDetector(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos centerPos = context.getClickedPos();
        Player player = context.getPlayer();

        if (!level.isClientSide()) {
            int radius = 12;
            double maxDistanceSq = radius * radius;

            BlockPos minCorner = centerPos.offset(-radius, -radius, -radius);
            BlockPos maxCorner = centerPos.offset(radius, radius, radius);

            java.util.Optional<BlockPos> foundPos = BlockPos.betweenClosedStream(minCorner, maxCorner)
                    .filter(pos -> pos.distSqr(centerPos) <= maxDistanceSq)
                    .filter(pos -> isValuableBlock(level.getBlockState(pos)))
                    .min(java.util.Comparator.comparingDouble(pos -> pos.distSqr(centerPos)))
                    .map(BlockPos::immutable);

            if (foundPos.isPresent()) {
                BlockState blockState = level.getBlockState(foundPos.get());

                outputValuableCoordinates(foundPos.get(), player, blockState.getBlock());

                context.getItemInHand().hurtAndBreak(1, player, context.getHand());
                level.playSound(null, centerPos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.5f, 1f);
                spawnFoundParticles(level, centerPos, blockState);
            } else {
                outputNoValuablesFound(player);
            }
        }

        return InteractionResult.SUCCESS;
    }

    private void spawnFoundParticles(Level level, BlockPos positionClicked, BlockState blockState) {
        for(int i = 0; i < 20; i++) {
            ServerLevel serverLevel = (ServerLevel) level;

            serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, blockState),
                    positionClicked.getX() + 0.5d, positionClicked.getY() + 1, positionClicked.getZ() + 0.5d, 1,
                    Math.cos(i * 18) * 0.15d, 0.15d, Math.sin(i * 18) * 0.15d, 0.1);
        }
    }

    private void outputNoValuablesFound(Player player) {
        player.sendSystemMessage(Component.translatable("item.wastedlands.wasted_shard_detector.no_valuables"));
    }

    private void outputValuableCoordinates(BlockPos position, Player player, Block block) {
        player.sendSystemMessage(Component.literal("There is wasted shard nearby"));
    }

    private boolean isValuableBlock(BlockState blockState) {
        return blockState.is(ModBlocks.WastedShardSoilBlock);
    }
}
