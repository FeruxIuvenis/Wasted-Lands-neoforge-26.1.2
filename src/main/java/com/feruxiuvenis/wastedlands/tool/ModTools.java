package com.feruxiuvenis.wastedlands.tool;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.item.ModToolTiers;
import com.feruxiuvenis.wastedlands.tool.combat.Hreinbani;
import com.feruxiuvenis.wastedlands.tool.combat.Svikbani;
import com.feruxiuvenis.wastedlands.tool.passive.Malmsprengr;
import com.feruxiuvenis.wastedlands.tool.combat.Oathfang;
import com.feruxiuvenis.wastedlands.tool.combat.Sloseribrand;
import com.feruxiuvenis.wastedlands.tool.passive.WastedShardDetector;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTools {

    public static final DeferredRegister.Items TOOLS = DeferredRegister.createItems(WastedLands.MODID);

    public static final DeferredItem<Item> WastedShardDetector = TOOLS.registerItem("wasted_shard_detector",
            properties -> new WastedShardDetector(properties.durability(128)));

    public static final DeferredItem<Item> WastedSword = TOOLS.registerItem("wasted_sword",
            properties -> new Item(properties.sword(ModToolTiers.WastedTier, 3f, -2.4f).fireResistant()));

    public static final DeferredItem<Item> WastedAxe = TOOLS.registerItem("wasted_axe",
            properties -> new Item(properties.axe(ModToolTiers.WastedTier, 5f, -2.4f).fireResistant()));

    public static final DeferredItem<Item> WastedPickaxe = TOOLS.registerItem("wasted_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolTiers.WastedTier, 1f, -2.4f).fireResistant()));

    public static final DeferredItem<Item> WastedShovel = TOOLS.registerItem("wasted_shovel",
            properties -> new Item(properties.shovel(ModToolTiers.WastedTier, 1f, -2.4f).fireResistant()));

    public static final DeferredItem<Item> WastedHoe = TOOLS.registerItem("wasted_hoe",
            properties -> new Item(properties.hoe(ModToolTiers.WastedTier, -1f, -2.4f).fireResistant()));

    public static final DeferredItem<Item> WastedSpear = TOOLS.registerItem("wasted_spear",
            properties -> new Item(properties.spear(ToolMaterial.NETHERITE, 1.2F, 1.3F, 0.4F,
                    2F, 8.5F, 4.5F, 5.1F, 7.75F, 4.6F).fireResistant()));


    public static final DeferredItem<Item> SloseriBrandSword = TOOLS.registerItem("sloseribrand_sword",
            properties -> new Sloseribrand(properties.pickaxe(ModToolTiers.SloseriBrandTier, 5f, -2f).fireResistant()));

    public static final DeferredItem<Oathfang> OathfangAxe = TOOLS.registerItem("oathfang_axe",
                    properties -> new Oathfang(ModToolTiers.OathfangAxeTier, properties));

    public static final DeferredItem<Malmsprengr> MalmsprengrPickaxe = TOOLS.registerItem("malmsprengr_pickaxe",
                    properties -> new Malmsprengr(properties.pickaxe(ModToolTiers.MalmsprengrTier, 3f, -2f).fireResistant()));

    public static final DeferredItem<Hreinbani> HreinbaniSpear = TOOLS.registerItem("hreinbani_spear",
            properties -> new Hreinbani(ModToolTiers.HreinbaniSpearTier, properties));
    public static final DeferredItem<Svikbani> SvikbaniSpear = TOOLS.registerItem("svikbani_spear",
            properties -> new Svikbani(ModToolTiers.HreinbaniSpearTier, properties));

//    public static final DeferredItem<Item> WastedWand = TOOLS.registerItem("wasted_wand",
//            properties -> new Item(properties.sword(ModToolTiers.WastedTier, 3f, -2.4f)));

    public static ResourceKey<Item> getToolRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus) {
        TOOLS.register(eventBus);
    }
}
