package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModItems;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.awt.event.ItemListener;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "WastedLands Recipes";
        }
    }

    @Override
    protected void buildRecipes() {

        // Crafting Table

        // Shaped
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WastedBrickBlock.get(), 9)
                .pattern("aaa")
                .pattern("aaa")
                .pattern("aaa")
                .define('a', ModBlocks.WastedSoilBlock.get())
                .unlockedBy(getHasName(ModBlocks.WastedSoilBlock.get()), has(ModBlocks.WastedSoilBlock.get()))
                .group("wastedlands")
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.WastedCrystal.get())
                .pattern("aa")
                .pattern("aa")
                .define('a', ModItems.WastedShard.get())
                .unlockedBy(getHasName(ModItems.WastedShard.get()), has(ModItems.WastedShard.get()))
                .group("wastedlands")
                .save(output);

        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WastedWall.get())
                .pattern("a")
                .pattern("a")
                .define('a', ModBlocks.WastedBrickBlock)
                .unlockedBy(getHasName(ModBlocks.WastedBrickBlock.get()), has(ModBlocks.WastedBrickBlock.get()))
                .group("wastedlands")
                .save(output);

        shaped(RecipeCategory.COMBAT, ModTools.WastedSword.get())
                .pattern("www")
                .pattern(" s ")
                .pattern(" s ")
                .define('w', ModItems.WastedShard)
                .define('s', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(ModItems.WastedShard.get()), has(ModItems.WastedShard.get()))
                .group("wastedlands")
                .save(output);

        shaped(RecipeCategory.COMBAT, ModTools.WastedShovel.get())
                .pattern("w")
                .pattern("s")
                .pattern("s")
                .define('w', ModItems.WastedShard)
                .define('s', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(ModItems.WastedShard.get()), has(ModItems.WastedShard.get()))
                .group("wastedlands")
                .save(output);

        shaped(RecipeCategory.COMBAT, ModTools.WastedHoe.get())
                .pattern("ww")
                .pattern(" s")
                .pattern(" s")
                .define('w', ModItems.WastedShard)
                .define('s', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(ModItems.WastedShard.get()), has(ModItems.WastedShard.get()))
                .group("wastedlands")
                .save(output);

        shaped(RecipeCategory.COMBAT, ModTools.WastedSpear.get())
                .pattern("  w")
                .pattern(" s ")
                .pattern("s  ")
                .define('w', ModItems.WastedOrb)
                .define('s', ModItems.WastedShard)
                .unlockedBy(getHasName(ModItems.WastedShard.get()), has(ModItems.WastedShard.get()))
                .group("wastedlands")
                .save(output);


        // Shapeless
        shapeless(RecipeCategory.MISC, ModItems.WastedShard.get())
                .requires(ModBlocks.WastedShardSoilBlock.get())
                .unlockedBy(getHasName(ModBlocks.WastedShardSoilBlock.get()), has(ModBlocks.WastedShardSoilBlock.get()))
                .group("wastedlands")
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.WastedOrb)
                .requires(ModBlocks.WastedOrbSoilBlock.get())
                .unlockedBy(getHasName(ModBlocks.WastedOrbSoilBlock.get()), has(ModBlocks.WastedOrbSoilBlock.get()))
                .group("wastedlands")
                .save(output);

        // pressure plate, button
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WastedPressurePlate.get(), 1)
                .requires(Items.HEAVY_WEIGHTED_PRESSURE_PLATE)
                .requires(ModItems.WastedShard.get())
                .unlockedBy("has_wasted_shard", has(ModItems.WastedShard.get()))
                .save(output);
        shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WastedButton.get(), 1)
                .requires(Items.STONE_BUTTON)
                .requires(ModItems.WastedShard.get())
                .unlockedBy("has_wasted_shard", has(ModItems.WastedShard.get()))
                .save(output);

        // stair/slab
        stairBuilder(ModBlocks.WastedStairs.get(), Ingredient.of(ModBlocks.WastedBrickBlock))
                .unlockedBy(getHasName(ModBlocks.WastedBrickBlock.get()), has(ModBlocks.WastedBrickBlock.get()))
                .group("wastedlands").save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WastedSlabs.get(), ModBlocks.WastedBrickBlock.get());


        List<ItemLike> SHARD_SMELTABLES = List.of(
                ModBlocks.WastedShardSoilBlock
        );

        List<ItemLike> BLOCK_SMELTABLES = List.of(
                ModBlocks.WastedSoilBlock
        );

        // Smelting/Blasting/Smoking ores

        oreSmelting(SHARD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.WastedShard, 0.25f, 200, "wastedlands");
        oreBlasting(SHARD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.WastedShard, 0.25f, 100, "wastedlands");

        oreSmelting(BLOCK_SMELTABLES, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.WastedBrickBlock, 0.25f, 100, "wastedlands");
        oreBlasting(BLOCK_SMELTABLES, RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, ModBlocks.WastedBrickBlock, 0.25f, 100, "wastedlands");
    }
}














