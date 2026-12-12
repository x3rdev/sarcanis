package com.github.x3rdev.sarcanis.common.item;

import com.github.x3rdev.sarcanis.common.entity.projectile.BioplasmaProjectile;
import com.github.x3rdev.sarcanis.common.registry.ItemRegistry;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class Bioplasma extends Item {
    public Bioplasma(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide && !player.getCooldowns().isOnCooldown(this)) {
            Inventory inventory = player.getInventory();
            for (ItemStack items : inventory.items) {
                if (player.isCreative() && !player.isSpectator()) fireProjectile(level, player);
                else if (items.is(ItemRegistry.BIOPLASMA_AMMO)) {
                    items.shrink(1);
                    fireProjectile(level, player);
                    player.getCooldowns().addCooldown(this, 15);
                    break;
                }
            }
        }
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }

    private void fireProjectile(Level level, Player player) {
        BioplasmaProjectile projectile = new BioplasmaProjectile(level, player);
        projectile.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, projectile.momentum, 0.0F);
        level.addFreshEntity(projectile);
    }
}
