package com.feruxiuvenis.wastedlands.item;

import com.feruxiuvenis.wastedlands.WastedLands; // your main mod class / MOD_ID holder
import com.feruxiuvenis.wastedlands.tool.combat.SpearDashState;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, WastedLands.MODID);

    public static final Supplier<AttachmentType<SpearDashState>> SPEAR_DASH =
            ATTACHMENT_TYPES.register("spear_dash", () -> AttachmentType.builder(SpearDashState::new).build());

    private ModAttachments() {}
}