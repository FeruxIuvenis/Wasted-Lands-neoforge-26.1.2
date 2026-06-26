package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModLootTableProvider extends BlockLootSubProvider {
    protected ModLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.WastedSoilBlock.get());
        dropSelf(ModBlocks.WastedWoodBlock.get());

        add(ModBlocks.WastedShardSoilBlock.get(),
                createOreDrop(ModBlocks.WastedShardSoilBlock.get(), ModItems.WastedShard.get()));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
