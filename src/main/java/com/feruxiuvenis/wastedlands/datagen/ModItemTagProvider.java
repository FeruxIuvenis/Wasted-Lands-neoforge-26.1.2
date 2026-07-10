package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.item.ModItems;
import com.feruxiuvenis.wastedlands.item.ModTags;
import com.feruxiuvenis.wastedlands.item.ModToolTiers;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, WastedLands.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModTags.Items.TransformableItems)
                .add(Items.IRON_INGOT)
                .add(Items.REDSTONE)
                .add(Items.COPPER_INGOT)
                .add(ModItems.WastedShard.get());

        tag(ModTags.Items.WastedRepairable)
                .add(ModItems.WastedShard.get());

        tag(ItemTags.SWORDS).add(ModTools.WastedSword.get());
        tag(ItemTags.PICKAXES).add(ModTools.WastedPickaxe.get()).add(ModTools.MalmsprengrPickaxe.get());
        tag(ItemTags.SHOVELS).add(ModTools.WastedShovel.get());
        tag(ItemTags.AXES).add(ModTools.WastedAxe.get());
        tag(ItemTags.HOES).add(ModTools.WastedHoe.get());
        tag(ItemTags.SPEARS).add(ModTools.WastedSpear.get());


        tag(ItemTags.HEAD_ARMOR).add(ModItems.WastedHelmet.get());
        tag(ItemTags.CHEST_ARMOR).add(ModItems.WastedChestplate.get());
        tag(ItemTags.LEG_ARMOR).add(ModItems.WastedLeggings.get());
        tag(ItemTags.FOOT_ARMOR).add(ModItems.WastedBoots.get());
    }
}