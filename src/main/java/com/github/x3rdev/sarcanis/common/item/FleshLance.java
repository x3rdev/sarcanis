package com.github.x3rdev.sarcanis.common.item;

import com.github.x3rdev.sarcanis.client.renderer.FleshLanceRenderer;
import com.github.x3rdev.sarcanis.common.network.FleshLanceAttackScan;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

public class FleshLance extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public static final int MINIMUM_DASH_TIME = 5;

    public FleshLance(Properties properties) {
        super(properties);
    }

    public static ItemAttributeModifiers createAttributes() {
        return ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 8.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.9F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND
                )
                .build();
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.SPEAR;
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        int timeCharged = this.getUseDuration(stack, entityLiving) - timeLeft;
        if (timeCharged < 10) return;
        if (level.isClientSide && entityLiving instanceof Player) {
            PacketDistributor.sendToServer(new FleshLanceAttackScan(timeCharged, 0));
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    public static float getMovement(int timeCharged) {
        return (float) Math.min(5, Math.sqrt(timeCharged));
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private FleshLanceRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null) this.renderer = new FleshLanceRenderer();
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

    public record Dash(int timeCharged, int tickStarted, String UUID, AtomicReference<Integer> ticksSpentTooSlow) {
        public static final List<Dash> ACTIVE_DASHES = new ArrayList<>();
        public static final List<Dash> FLAGGED_DASHES = new ArrayList<>();

        public Dash(int timeCharged, int tickStarted, String UUID) {
            this(timeCharged, tickStarted, UUID, new AtomicReference<>(0));
        }

        public void incrementTicksSpentTooSlow() {
            this.ticksSpentTooSlow.set(this.ticksSpentTooSlow.get() + 1);
        }

        public static void clearFlaggedDashes() {
            ACTIVE_DASHES.removeAll(FLAGGED_DASHES);
            FLAGGED_DASHES.clear();
        }
    }
}
