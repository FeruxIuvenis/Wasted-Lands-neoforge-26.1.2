package com.feruxiuvenis.wastedlands.tool.armor;

import com.feruxiuvenis.wastedlands.WastedLands;
import com.feruxiuvenis.wastedlands.item.ModTags;
import com.google.common.collect.Maps;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.Map;

public class ModMaterials {
    // Define ROOTID with explicit <Registry<EquipmentAsset>> type rather than a wildcard
    public static final ResourceKey<? extends Registry<EquipmentAsset>> ROOTID =
            ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final ResourceKey<EquipmentAsset> WastedKey =
            ResourceKey.create(ROOTID, Identifier.fromNamespaceAndPath(WastedLands.MODID, "wasted"));

    public static final ArmorMaterial WastedArmorMaterial = new ArmorMaterial(1200,
            makeDefense(4, 7, 9, 4, 11), 16, SoundEvents.ARMOR_EQUIP_COPPER,
            4f, 0.1f, ModTags.Items.WastedRepairable, WastedKey);


    public static final ToolMaterial WastedToolMaterial = new ToolMaterial(
            ModTags.Blocks.IncorrectForWastedTool,
            500,
            10f,
            6f,
            30,
            ModTags.Items.WastedRepairable
    );

    private static Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return Maps.newEnumMap(
                Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body)
        );
    }
}