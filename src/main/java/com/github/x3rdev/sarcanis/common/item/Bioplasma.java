package com.github.x3rdev.sarcanis.common.item;

import com.github.x3rdev.sarcanis.client.renderer.BioplasmaRenderer;
import com.github.x3rdev.sarcanis.common.entity.projectile.BioplasmaProjectile;
import com.github.x3rdev.sarcanis.common.registry.ItemRegistry;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public class Bioplasma extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public Bioplasma(Item.Properties properties) {
        super(properties);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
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

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private BioplasmaRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null) this.renderer = new BioplasmaRenderer();
                return this.renderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
