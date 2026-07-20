package com.feruxiuvenis.wastedlands.item;

import com.feruxiuvenis.wastedlands.WastedLands;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> WasteDetectables = createTag("waste_detectables");

        public static final TagKey<Block> NeedsWastedTool = createTag("needs_wasted_tool");
        public static final TagKey<Block> IncorrectForWastedTool = createTag("incorrect_for_wasted_tool");

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(Identifier.fromNamespaceAndPath(WastedLands.MODID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> TransformableItems = createTag("transformable_items");
        public static final TagKey<Item> WastedRepairable = createTag("wasted_repairable");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath(WastedLands.MODID, name));
        }
    }

    public static class Mobs {
        public static final TagKey<EntityType<?>> WastedMobTag = TagKey.create(
                Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(WastedLands.MODID, "wasted_mobs")
        );

        private void ModEntityTags() {}
    }
}