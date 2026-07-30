package com.feruxiuvenis.wastedlands.block;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.block.custom.SlowingBlock;
import com.feruxiuvenis.wastedlands.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(WastedLands.MODID);


    public static final DeferredBlock<Block> WastedBrickBlock = registerBlock("wasted_brick_block",
            properties -> new Block(properties.strength(2f)
                    .sound(SoundType.NETHER_BRICKS)));

    public static final DeferredBlock<Block> WastedSoilBlock = registerBlock("wasted_soil_block",
            properties -> new SlowingBlock(properties
                    .strength(0.5f)
                    .sound(SoundType.GRAVEL), 0.4f));
    public static final DeferredBlock<Block> WastedShardSoilBlock = registerBlock("wasted_shard_soil_block",
            properties -> new SlowingBlock(properties
                    .strength(3f), 0.2f));
    public static final DeferredBlock<Block> WastedOrbSoilBlock = registerBlock("wasted_orb_soil_block",
            properties -> new SlowingBlock(properties
                    .strength(1f)
                    .sound(SoundType.SCULK_CATALYST), 0.1f));

    public static final DeferredBlock<Block> WastedWall = registerBlock("wasted_wall",
            properties -> new WallBlock(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)));

    public static final DeferredBlock<Block> WastedPressurePlate = registerBlock("wasted_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.STONE, properties
                    .mapColor(MapColor.COLOR_BLACK).forceSolidOn().instrument(NoteBlockInstrument.BASS)
                    .requiresCorrectToolForDrops().noCollision().strength(0.5f).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> WastedButton = registerBlock("wasted_button",
            properties -> new ButtonBlock(BlockSetType.IRON, 20, properties
                    .noCollision().strength(0.5F).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> WastedTrapdoor = registerBlock("wasted_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.OAK, properties.strength(2F)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).noOcclusion()));
    public static final DeferredBlock<Block> WastedDoor = registerBlock("wasted_door",
            properties -> new DoorBlock(BlockSetType.OAK, properties.strength(2F)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).noOcclusion()));

    public static final DeferredBlock<Block> WastedStairs = registerBlock("wasted_stairs",
            properties -> new StairBlock(ModBlocks.WastedBrickBlock.get().defaultBlockState(),
                    properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)));

    public static final DeferredBlock<Block> WastedSlabs = registerBlock("wasted_slabs",
            properties -> new SlabBlock(properties.strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static ResourceKey<Block> getBlockRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
