package com.feruxiuvenis.wastedlands.mixin;

import com.feruxiuvenis.wastedlands.tool.ModTools;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class UnbreakablePickaxeMixin {
    @Inject(method = "getDestroyProgress", at = @At("HEAD"), cancellable = true)
    private void wastedlands$allowBreakingUnbreakables(
            BlockState state,
            Player player,
            BlockGetter level,
            BlockPos pos,
            CallbackInfoReturnable<Float> cir
    ) {
        if (state.getDestroySpeed(level, pos) == -1.0F
                && player.getMainHandItem().is(ModTools.MalmsprengrPickaxe.get())) {
            System.out.println("[wastedlands] mixin fired, side=" + (level.getClass().getSimpleName()));
            float fakeHardness = 50.0F;
            int divisor = 30; // our pickaxe always counts as "correct tool" for these blocks
            cir.setReturnValue(player.getDestroySpeed(state, pos) / fakeHardness / divisor);
        }
    }
}