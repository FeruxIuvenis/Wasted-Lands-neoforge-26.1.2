package com.feruxiuvenis.wastedlands.item;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.tool.armor.ModMaterials;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WastedLands.MODID);


    public static final DeferredItem<Item> WastedShard = ITEMS.registerSimpleItem("wasted_shard");
    public static final DeferredItem<Item> WastedCrystal = ITEMS.registerSimpleItem("wasted_crystal");
    public static final DeferredItem<Item> WastedOrb = ITEMS.registerSimpleItem("wasted_orb");

    public static final DeferredItem<Item> WastedHelmet = ITEMS.registerItem("wasted_helmet",
            properties -> new Item(properties.humanoidArmor(ModMaterials.WastedArmorMaterial, ArmorType.HELMET)));
    public static final DeferredItem<Item> WastedChestplate = ITEMS.registerItem("wasted_chestplate",
            properties -> new Item(properties.humanoidArmor(ModMaterials.WastedArmorMaterial, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> WastedLeggings = ITEMS.registerItem("wasted_leggings",
            properties -> new Item(properties.humanoidArmor(ModMaterials.WastedArmorMaterial, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> WastedBoots = ITEMS.registerItem("wasted_boots",
            properties -> new Item(properties.humanoidArmor(ModMaterials.WastedArmorMaterial, ArmorType.BOOTS)));

    public static ResourceKey<Item> getItemRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
