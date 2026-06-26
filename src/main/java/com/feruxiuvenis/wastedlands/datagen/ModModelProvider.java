package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, WastedLands.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.WastedShard.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WastedCrystal.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WastedOrb.get(), ModelTemplates.FLAT_ITEM);

        blockModels.createTrivialCube(ModBlocks.WastedBrickBlock.get());
        blockModels.createTrivialCube(ModBlocks.WastedSoilBlock.get());
        blockModels.createTrivialCube(ModBlocks.WastedWoodBlock.get());
    }
}
