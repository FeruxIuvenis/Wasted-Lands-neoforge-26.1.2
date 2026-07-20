package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModTags;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.event.IModBusEvent;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modid) {
        super(output, lookupProvider, modid);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.WastedBrickBlock.get())
                .add(ModBlocks.WastedShardSoilBlock.get())
                .add(ModBlocks.WastedOrbSoilBlock.get())
                .add(ModBlocks.WastedStairs.get())
                .add(ModBlocks.WastedSlabs.get())
                .add(ModBlocks.WastedButton.get())
                .add(ModBlocks.WastedPressurePlate.get())
                .add(ModBlocks.WastedWall.get())
                .add(ModBlocks.WastedTrapdoor.get())
                .add(ModBlocks.WastedDoor.get())
                .add(Blocks.BEDROCK)
                .add(Blocks.BARRIER)
                .add(Blocks.END_PORTAL_FRAME)
                .add(Blocks.TRIAL_SPAWNER)
                .add(Blocks.TRAPPED_CHEST);


        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.WastedBrickBlock.get())
                .add(ModBlocks.WastedShardSoilBlock.get())
                .add(ModBlocks.WastedOrbSoilBlock.get())
                .add(ModBlocks.WastedStairs.get())
                .add(ModBlocks.WastedSlabs.get())
                .add(ModBlocks.WastedButton.get())
                .add(ModBlocks.WastedPressurePlate.get())
                .add(ModBlocks.WastedWall.get())
                .add(ModBlocks.WastedTrapdoor.get())
                .add(ModBlocks.WastedDoor.get());


        tag(BlockTags.PRESSURE_PLATES).add(ModBlocks.WastedPressurePlate.get());
        tag(BlockTags.BUTTONS).add(ModBlocks.WastedButton.get());
        tag(BlockTags.SLABS).add(ModBlocks.WastedSlabs.get());
        tag(BlockTags.STAIRS).add(ModBlocks.WastedStairs.get());
        tag(BlockTags.WALLS).add(ModBlocks.WastedWall.get());
        tag(BlockTags.TRAPDOORS).add(ModBlocks.WastedTrapdoor.get());
        tag(BlockTags.DOORS).add(ModBlocks.WastedDoor.get());

        tag(ModTags.Blocks.NeedsWastedTool)
                .add(ModBlocks.WastedOrbSoilBlock.get());

    }
}
