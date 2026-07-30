package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modid) {
        super(output, lookupProvider, modid);
    }

    private static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(getRK(ModBlocks.WastedBrickBlock.get()))
                .add(getRK(ModBlocks.WastedShardSoilBlock.get()))
                .add(getRK(ModBlocks.WastedOrbSoilBlock.get()))
                .add(getRK(ModBlocks.WastedStairs.get()))
                .add(getRK(ModBlocks.WastedSlabs.get()))
                .add(getRK(ModBlocks.WastedButton.get()))
                .add(getRK(ModBlocks.WastedPressurePlate.get()))
                .add(getRK(ModBlocks.WastedWall.get()))
                .add(getRK(ModBlocks.WastedTrapdoor.get()))
                .add(getRK(ModBlocks.WastedDoor.get()))
                .add(getRK(Blocks.BEDROCK))
                .add(getRK(Blocks.BARRIER))
                .add(getRK(Blocks.END_PORTAL_FRAME))
                .add(getRK(Blocks.TRIAL_SPAWNER))
                .add(getRK(Blocks.TRAPPED_CHEST));


        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(getRK(ModBlocks.WastedBrickBlock.get()))
                .add(getRK(ModBlocks.WastedShardSoilBlock.get()))
                .add(getRK(ModBlocks.WastedOrbSoilBlock.get()))
                .add(getRK(ModBlocks.WastedStairs.get()))
                .add(getRK(ModBlocks.WastedSlabs.get()))
                .add(getRK(ModBlocks.WastedButton.get()))
                .add(getRK(ModBlocks.WastedPressurePlate.get()))
                .add(getRK(ModBlocks.WastedWall.get()))
                .add(getRK(ModBlocks.WastedTrapdoor.get()))
                .add(getRK(ModBlocks.WastedDoor.get()));

        tag(BlockTags.PRESSURE_PLATES).add(getRK(ModBlocks.WastedPressurePlate.get()));
        tag(BlockTags.BUTTONS).add(getRK(ModBlocks.WastedButton.get()));
        tag(BlockTags.SLABS).add(getRK(ModBlocks.WastedSlabs.get()));
        tag(BlockTags.STAIRS).add(getRK(ModBlocks.WastedStairs.get()));
        tag(BlockTags.WALLS).add(getRK(ModBlocks.WastedWall.get()));
        tag(BlockTags.TRAPDOORS).add(getRK(ModBlocks.WastedTrapdoor.get()));
        tag(BlockTags.DOORS).add(getRK(ModBlocks.WastedDoor.get()));

        tag(BlockTags.PRESSURE_PLATES).add(getRK(ModBlocks.WastedPressurePlate.get()));
        tag(BlockTags.BUTTONS).add(getRK(ModBlocks.WastedButton.get()));
        tag(BlockTags.SLABS).add(getRK(ModBlocks.WastedSlabs.get()));
        tag(BlockTags.STAIRS).add(getRK(ModBlocks.WastedStairs.get()));
        tag(BlockTags.WALLS).add(getRK(ModBlocks.WastedWall.get()));
        tag(BlockTags.TRAPDOORS).add(getRK(ModBlocks.WastedTrapdoor.get()));
        tag(BlockTags.DOORS).add(getRK(ModBlocks.WastedDoor.get()));

        tag(ModTags.Blocks.NeedsWastedTool)
                .add(getRK(ModBlocks.WastedOrbSoilBlock.get()));
        tag(ModTags.Blocks.NeedsWastedTool)
                .add(getRK(ModBlocks.WastedOrbSoilBlock.get()));
    }
}