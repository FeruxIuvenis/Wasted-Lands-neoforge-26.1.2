package com.feruxiuvenis.wastedlands.event;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

@EventBusSubscriber(modid = WastedLands.MODID)
public class MalmsprengrDropHandler {
    @SubscribeEvent
    public static void onBlockDrops(BlockDropsEvent event) {
        if (event.getTool().is(ModTools.MalmsprengrPickaxe.get())) {
            event.getDrops().clear();
            ItemStack selfDrop = new ItemStack(event.getState().getBlock());
            event.getDrops().add(new ItemEntity(
                    event.getLevel(),
                    event.getPos().getX() + 0.5,
                    event.getPos().getY() + 0.5,
                    event.getPos().getZ() + 0.5,
                    selfDrop
            ));
        }
    }
}