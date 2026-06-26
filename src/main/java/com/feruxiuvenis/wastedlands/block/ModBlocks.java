package com.feruxiuvenis.wastedlands.block;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(WastedLands.MODID);

    public static final DeferredBlock<Block> WastedSoilBlock = registerBlock("wasted_soil_block",
            properties -> new Block(properties.strength(0.5f)
                    .sound(SoundType.GRAVEL)));

    public static final DeferredBlock<Block> WastedBrickBlock = registerBlock("wasted_brick_block",
            properties -> new Block(properties.strength(2f)
                    .sound(SoundType.NETHER_BRICKS)));

    public static final DeferredBlock<Block> WastedWoodBlock = registerBlock("wasted_wood_block",
            properties -> new Block(properties.strength(2f)
                    .sound(SoundType.WOOD)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
