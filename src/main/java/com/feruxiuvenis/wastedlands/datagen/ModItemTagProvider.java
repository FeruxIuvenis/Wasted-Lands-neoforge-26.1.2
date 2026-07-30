package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.item.ModItems;
import com.feruxiuvenis.wastedlands.item.ModTags;
import com.feruxiuvenis.wastedlands.item.ModToolTiers;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, WastedLands.MODID);
    }

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModTags.Items.TransformableItems)
                .add(getRK(Items.IRON_INGOT))
                .add(getRK(Items.REDSTONE))
                .add(getRK(Items.COPPER_INGOT))
                .add(getRK(ModItems.WastedShard.get()));

        tag(ModTags.Items.WastedRepairable)
                .add(getRK(ModItems.WastedShard.get()));

        tag(ItemTags.SWORDS).add(getRK(ModTools.WastedSword.get()));
        tag(ItemTags.PICKAXES).add(getRK(ModTools.WastedPickaxe.get())).add(getRK(ModTools.MalmsprengrPickaxe.get()));
        tag(ItemTags.SHOVELS).add(getRK(ModTools.WastedShovel.get()));
        tag(ItemTags.AXES).add(getRK(ModTools.WastedAxe.get()));
        tag(ItemTags.HOES).add(getRK(ModTools.WastedHoe.get()));
        tag(ItemTags.SPEARS).add(getRK(ModTools.WastedSpear.get()));


        tag(ItemTags.HEAD_ARMOR).add(getRK(ModItems.WastedHelmet.get()));
        tag(ItemTags.CHEST_ARMOR).add(getRK(ModItems.WastedChestplate.get()));
        tag(ItemTags.LEG_ARMOR).add(getRK(ModItems.WastedLeggings.get()));
        tag(ItemTags.FOOT_ARMOR).add(getRK(ModItems.WastedBoots.get()));
    }
}