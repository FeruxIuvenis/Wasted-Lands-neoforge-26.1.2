package com.feruxiuvenis.wastedlands.datagen;

import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.WastedSoilBlock.get());
        dropSelf(ModBlocks.WastedBrickBlock.get());
        dropSelf(ModBlocks.WastedStairs.get());
        dropSelf(ModBlocks.WastedButton.get());
        dropSelf(ModBlocks.WastedPressurePlate.get());
        dropSelf(ModBlocks.WastedWall.get());
        dropSelf(ModBlocks.WastedDoor.get());
        dropSelf(ModBlocks.WastedTrapdoor.get());

        add(ModBlocks.WastedSlabs.get(), this::createSlabItemTable);

        add(ModBlocks.WastedShardSoilBlock.get(),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ConstantValue.exactly(1.0f))
                                        .add(LootItem.lootTableItem(ModItems.WastedShard.get()))
                        )
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ConstantValue.exactly(1.0F))
                                        .add(LootItem.lootTableItem(ModBlocks.WastedSoilBlock.get())) // Drops exactly 2 flint
                        ));

        add(ModBlocks.WastedOrbSoilBlock.get(), createOreDrop(ModBlocks.WastedOrbSoilBlock.get(), ModItems.WastedOrb.get()));

    }

    @Override
    public Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
