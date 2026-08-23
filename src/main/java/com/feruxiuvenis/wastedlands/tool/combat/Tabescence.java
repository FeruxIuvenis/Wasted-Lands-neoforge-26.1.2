//package com.feruxiuvenis.wastedlands.tool.combat;
//
//import com.feruxiuvenis.wastedlands.entity.ModEntities;
//
//import com.feruxiuvenis.wastedlands.entity.TabescenceProjectile;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.sounds.SoundSource;
//import net.minecraft.world.InteractionHand;
//import net.minecraft.world.InteractionResult;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.level.Level;
//
//public class Tabescence extends Item {
//
//    public Tabescence(Properties properties) {
//        super(properties);
//    }
//
//    @Override
//    public InteractionResult use(Level level, Player player, InteractionHand hand) {
//        ItemStack stack = player.getItemInHand(hand);
//
//        if (!level.isClientSide()) {
//            var projectile = new TabescenceProjectile(
//                    ModEntities.TABESCENCE_PROJECTILE.get(),
//                    player,
//                    level
//            );
//            projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
//            level.addFreshEntity(projectile);
//
//            player.getCooldowns().addCooldown(this.getDefaultInstance(), 20); // 1s, optional
//        }
//
//        level.playSound(null, player.getX(), player.getY(), player.getZ(),
//                SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1.0F, 1.0F);
//
//        return InteractionResult.SUCCESS;
//    }
//}