package com.feruxiuvenis.wastedlands.tool.combat;

import com.feruxiuvenis.wastedlands.entity.ModEntities;
import com.feruxiuvenis.wastedlands.entity.OathfangAxeProjectile;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * A single item that behaves as:
 *  - A normal axe for wood-cutting/stripping (inherited from AxeItem -> DiggerItem,
 *    driven entirely by the vanilla Tool data component, so left-click mining and
 *    right-click log-stripping "just work").
 *  - A high-damage melee weapon (via the WEAPON / ATTRIBUTE_MODIFIERS components
 *    set up in the material + properties below).
 *  - A boomerang-style throwable: right-clicking throws it as a projectile that
 *    always returns to the thrower once it reaches max travel distance or hits
 *    something, regardless of enchantments.
 *
 * NOTE ON DURABILITY: because the axe can be thrown, we do NOT remove it from the
 * player's hand/inventory permanently on throw - it becomes "in flight" as an
 * entity carrying a copy of the real ItemStack (with its actual damage value),
 * and that exact stack is returned to the player's inventory when the projectile
 * gets back to them. If it's lost (falls in the void, etc.) it's just gone, same
 * as any dropped item.
 */
public class Oathfang extends AxeItem {

    // Tune these to taste. Attack damage bonus / attack speed follow the same
    // convention as vanilla axes (see ToolMaterial docs: "varying for axes").
    private static final float ATTACK_DAMAGE_BONUS = 9.0F;   // high damage vs. ~6 for a diamond axe
    private static final float ATTACK_SPEED = -3.0F;

    public Oathfang(ToolMaterial material, Item.Properties properties) {
        // AxeItem(ToolMaterial, attackDamageBonus, attackSpeed, Item.Properties) - 26.1 signature.
        super(material, ATTACK_DAMAGE_BONUS, ATTACK_SPEED, properties.stacksTo(1));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // Sneak + right-click throws it. Plain right-click keeps normal AxeItem
        // behavior (stripping logs etc.) via super.use().
        if (!player.isShiftKeyDown()) {
            return super.use(level, player, hand);
        }

        if (!level.isClientSide()) {
            OathfangAxeProjectile projectile = new OathfangAxeProjectile(
                    ModEntities.OATHFANG_AXE_PROJECTILE.get(), player, level, stack.copy());

            Vec3 look = player.getLookAngle();
            projectile.shoot(look.x, look.y, look.z, 2.5F, 0.5F); // velocity, inaccuracy
            level.addFreshEntity(projectile);

            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1.0F, 1.0F);
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        player.getCooldowns().addCooldown(this.getDefaultInstance(), 10); // small cooldown so it can't be spammed

        // Empty the hand now that the axe is in flight; it's returned to the
        // player's inventory by OathfangAxeProjectile#returnToOwner later.
        return InteractionResult.SUCCESS.heldItemTransformedTo(ItemStack.EMPTY);
    }
}