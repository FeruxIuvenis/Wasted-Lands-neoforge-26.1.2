package com.feruxiuvenis.wastedlands.entity;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = "wastedlands", value = Dist.CLIENT)
public class ModEntityRenderers {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // ThrownItemRenderer is the same class vanilla uses for snowballs/eggs/ender
        // pearls: it just draws the ItemStack returned by ItemSupplier#getItem() as a
        // small floating icon following the entity. ThrowableAxeProjectile implements
        // ItemSupplier, so this "just works" with zero extra rendering code.
        event.registerEntityRenderer(ModEntities.THROWABLE_AXE.get(), ThrownItemRenderer::new);
    }
}
