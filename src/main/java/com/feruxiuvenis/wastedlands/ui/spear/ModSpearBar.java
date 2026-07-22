//package com.feruxiuvenis.wastedlands.ui.spear;
//
//import com.feruxiuvenis.wastedlands.tool.combat.ModSpear;
//import net.minecraft.client.DeltaTracker;
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiGraphics;
//import net.minecraft.client.gui.LayeredDraw;
//import net.minecraft.client.player.LocalPlayer;
//import net.minecraft.util.Mth;
//import net.minecraft.world.item.ItemStack;
//
///**
// * HUD layer: shows a small charge bar whenever the player is holding a ModSpear.
// * Dark grey track = just holding it. Purple fill = charge progress while winding up.
// */
//public final class ModSpearBar implements LayeredDraw.Layer {
//
//    private static final int BAR_WIDTH = 80;
//    private static final int BAR_HEIGHT = 4;
//
//    private static final int Y_OFFSET_FROM_BOTTOM = 39;
//
//    private static final int COLOR_BACKING = 0xA0000000;
//    private static final int COLOR_TRACK = 0xFF3A3A3A;
//    private static final int COLOR_FILL = 0xFF9B30FF;
//
//    @Override
//    public void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
//        Minecraft minecraft = Minecraft.getInstance();
//        LocalPlayer player = minecraft.player;
//        if (player == null || minecraft.options.hideGui) {
//            return;
//        }
//        if (!isHoldingSpear(player)) {
//            return;
//        }
//
//        int screenWidth = guiGraphics.guiWidth();
//        int screenHeight = guiGraphics.guiHeight();
//        int x = (screenWidth - BAR_WIDTH) / 2;
//        int y = screenHeight - Y_OFFSET_FROM_BOTTOM;
//
//        guiGraphics.fill(x - 1, y - 1, x + BAR_WIDTH + 1, y + BAR_HEIGHT + 1, COLOR_BACKING);
//        guiGraphics.fill(x, y, x + BAR_WIDTH, y + BAR_HEIGHT, COLOR_TRACK);
//
//        float chargeRatio = getChargeRatio(player);
//        if (chargeRatio > 0.0f) {
//            int filled = Math.round(BAR_WIDTH * chargeRatio);
//            if (filled > 0) {
//                guiGraphics.fill(x, y, x + filled, y + BAR_HEIGHT, COLOR_FILL);
//            }
//        }
//    }
//
//    private static boolean isHoldingSpear(LocalPlayer player) {
//        return player.getMainHandItem().getItem() instanceof ModSpear
//                || player.getOffhandItem().getItem() instanceof ModSpear;
//    }
//
//    private static float getChargeRatio(LocalPlayer player) {
//        if (!player.isUsingItem()) {
//            return 0.0f;
//        }
//        ItemStack using = player.getUseItem();
//        if (!(using.getItem() instanceof ModSpear)) {
//            return 0.0f;
//        }
//        int ticksInUse = player.getTicksUsingItem();
//        return Mth.clamp(ticksInUse / (float) ModSpear.MAX_CHARGE_TICKS, 0.0f, 1.0f);
//    }
//}