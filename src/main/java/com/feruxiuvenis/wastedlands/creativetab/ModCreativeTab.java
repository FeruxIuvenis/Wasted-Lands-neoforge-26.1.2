package com.feruxiuvenis.wastedlands.creativetab;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.item.ModItems;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import com.feruxiuvenis.wastedlands.tool.combat.Sloseribrand;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, WastedLands.MODID);

    public static final Supplier<CreativeModeTab> WASTEDLANDS_ITEM_TAB = CREATIVE_MODE_TABS.register("wastedlands_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.WastedOrb.get()))
                    .title(Component.translatable("creativetab.wastedlands.wastedlands"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.WastedShard);
                        output.accept(ModItems.WastedCrystal);
                        output.accept(ModItems.WastedOrb);


                        output.accept(ModTools.WastedShardDetector);

                        output.accept(ModTools.WastedSword);
                        output.accept(ModTools.WastedAxe);
                        output.accept(ModTools.WastedPickaxe);
                        output.accept(ModTools.WastedShovel);
                        output.accept(ModTools.WastedHoe);

                        output.accept(ModTools.SloseriBrandSword);
                        output.accept(ModTools.MalmsprengrPickaxe);
                        output.accept(ModTools.OathfangAxe);
                        output.accept(ModTools.HreinbaniSpear);
                        output.accept(ModTools.SvikbaniSpear);
                        output.accept(ModTools.ObryianAegisShield);
//                        output.accept(ModTools.TabescenceWand);

                        output.accept(ModItems.WastedHelmet);
                        output.accept(ModItems.WastedChestplate);
                        output.accept(ModItems.WastedLeggings);
                        output.accept(ModItems.WastedBoots);


                        output.accept(ModBlocks.WastedBrickBlock);
                        output.accept(ModBlocks.WastedSoilBlock);
                        output.accept(ModBlocks.WastedShardSoilBlock);
                        output.accept(ModBlocks.WastedOrbSoilBlock);
                        output.accept(ModBlocks.WastedWall);

                        output.accept(ModBlocks.WastedSlabs);
                        output.accept(ModBlocks.WastedStairs);

                        output.accept(ModBlocks.WastedTrapdoor);
                        output.accept(ModBlocks.WastedDoor);

                        output.accept(ModBlocks.WastedPressurePlate);
                        output.accept(ModBlocks.WastedButton);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
