package com.feruxiuvenis.wastedlands;

import com.feruxiuvenis.wastedlands.biomes.ModBiomes;
import com.feruxiuvenis.wastedlands.block.ModBlocks;
import com.feruxiuvenis.wastedlands.creativetab.ModCreativeTab;
import com.feruxiuvenis.wastedlands.effect.ModEffects;
import com.feruxiuvenis.wastedlands.entity.ModEntities;
import com.feruxiuvenis.wastedlands.item.ModAttachments;
import com.feruxiuvenis.wastedlands.item.ModItems;
import com.feruxiuvenis.wastedlands.tool.ModTools;
import com.feruxiuvenis.wastedlands.tool.combat.SpearDashHandler;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(WastedLands.MODID)
public class WastedLands {
    public static final String MODID = "wastedlands";

    public static final Logger LOGGER = LogUtils.getLogger();

    public WastedLands(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for mod loading
        modEventBus.addListener(this::commonSetup);

        ModAttachments.ATTACHMENT_TYPES.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeTab.register(modEventBus);
        ModTools.register(modEventBus);
        ModEffects.register(modEventBus);
        ModBiomes.register(MODID);
        ModEntities.ENTITY_TYPES.register(modEventBus);

        NeoForge.EVENT_BUS.register(SpearDashHandler.class);

        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}