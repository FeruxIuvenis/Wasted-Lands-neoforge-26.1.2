package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModItems;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import com.feruxiuvenis.wastedlands.tool.armor.ModMaterials;
import com.mojang.math.Transformation;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.block.model.BlockStateModelWrapper;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, WastedLands.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.WastedShard.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WastedCrystal.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WastedOrb.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModTools.WastedShardDetector.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateFlatItem(ModTools.WastedSword.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModTools.WastedAxe.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModTools.WastedPickaxe.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModTools.WastedShovel.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModTools.WastedHoe.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateSpear(ModTools.WastedSpear.get());

        itemModels.generateFlatItem(ModTools.SloseriBrandSword.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModTools.OathfangAxe.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModTools.MalmsprengrPickaxe.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateSpear(ModTools.HreinbaniSpear.get());
        itemModels.declareCustomModelItem(ModTools.ObryianAegisShield.get());
//        itemModels.generateFlatItem(ModTools.TabescenceWand.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateTrimmableItem(ModItems.WastedHelmet.get(), ModMaterials.WastedKey, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ModItems.WastedChestplate.get(), ModMaterials.WastedKey, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ModItems.WastedLeggings.get(), ModMaterials.WastedKey, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ModItems.WastedBoots.get(), ModMaterials.WastedKey, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);


        blockModels.createTrivialCube(ModBlocks.WastedSoilBlock.get());
        blockModels.createTrivialCube(ModBlocks.WastedShardSoilBlock.get());
        blockModels.createTrivialCube(ModBlocks.WastedOrbSoilBlock.get());

        blockModels.createDoor(ModBlocks.WastedDoor.get());

        blockModels.family(ModBlocks.WastedBrickBlock.get())
                .stairs(ModBlocks.WastedStairs.get())
                .slab(ModBlocks.WastedSlabs.get())
                .pressurePlate(ModBlocks.WastedPressurePlate.get())
                .button(ModBlocks.WastedButton.get())
                .wall(ModBlocks.WastedWall.get())
                .trapdoor(ModBlocks.WastedTrapdoor.get());
    }
}
