package com.feruxiuvenis.wastedlands.item;

import com.feruxiuvenis.wastedlands.WastedLands;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WastedLands.MODID);


    public static final DeferredItem<Item> WastedShard = ITEMS.registerSimpleItem("wasted_shard");
    public static final DeferredItem<Item> WastedCrystal = ITEMS.registerSimpleItem("wasted_crystal");
    public static final DeferredItem<Item> WastedOrb = ITEMS.registerSimpleItem("wasted_orb");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
