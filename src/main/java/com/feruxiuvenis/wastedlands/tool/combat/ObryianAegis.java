package com.feruxiuvenis.wastedlands.tool.combat;

import java.util.List;
import java.util.Optional;

import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BlocksAttacks;

public class ObryianAegis extends Item {
    public static final float REFLECT_PERCENTAGE = 0.30f;

    public ObryianAegis(Properties properties) {
        super(properties
                .stacksTo(1)
                .component(DataComponents.UNBREAKABLE, Unit.INSTANCE)
                .component(DataComponents.BLOCKS_ATTACKS, buildBlocking()));
    }
    private static BlocksAttacks buildBlocking() {
        return new BlocksAttacks(
                0.25f,
                0.25f,
                List.of(new BlocksAttacks.DamageReduction(
                        90f,
                        Optional.empty(),
                        0f,
                        1f)),
                new BlocksAttacks.ItemDamageFunction(0f, 0f, 0f),
                Optional.empty(),
                Optional.of(SoundEvents.SHIELD_BLOCK),
                Optional.of(SoundEvents.SHIELD_BREAK)
        );
    }
}