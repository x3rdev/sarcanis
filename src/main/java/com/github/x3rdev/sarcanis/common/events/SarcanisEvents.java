package com.github.x3rdev.sarcanis.common.events;

import com.github.x3rdev.sarcanis.common.item.FleshLance;
import com.github.x3rdev.sarcanis.common.utility.RayCastPicker;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.List;

import static com.github.x3rdev.sarcanis.common.item.FleshLance.Dash.ACTIVE_DASHES;
import static com.github.x3rdev.sarcanis.common.item.FleshLance.Dash.FLAGGED_DASHES;

public class SarcanisEvents {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        for (FleshLance.Dash dash : ACTIVE_DASHES) {
            if (dash.UUID().equals(player.getStringUUID())) {
                tickLanceDash(player, dash);
            }
        }

        FleshLance.Dash.clearFlaggedDashes();
    }

    private static void tickLanceDash(ServerPlayer player, FleshLance.Dash dash) {
        Entity cameraEntity = player.getCamera();
        MinecraftServer server = player.getServer();

        ItemStack itemStack = player.getMainHandItem();
        if (itemStack.getItem() instanceof FleshLance) {
            if (dash.ticksSpentTooSlow().get() > 4 && (player.onGround() || player.isInWater()) && server.getTickCount() - dash.tickStarted() > FleshLance.MINIMUM_DASH_TIME) {
                FLAGGED_DASHES.add(dash);
                return;
            }

            if (player.getKnownMovement().lengthSqr() < 0.1) dash.incrementTicksSpentTooSlow();
            float damage = (float) player.getDeltaMovement().dot(player.getLookAngle()) * FleshLance.getMovement(dash.timeCharged()) * 3f;

            LivingEntity taggedEntity = null;
            HitResult hitResult = RayCastPicker.unboundedHitCast(player, 0.0F, cameraEntity, 5.0D);
            if (hitResult instanceof EntityHitResult entityHitResult) {
                Entity entity = entityHitResult.getEntity();
                if (entity instanceof LivingEntity target) {
                    applyDamage(player, target, damage);
                    taggedEntity = target;
                }
            }

            LivingEntity tagged = taggedEntity;

            List<LivingEntity> nearbyEntities = player.level().getEntitiesOfClass(
                    LivingEntity.class,
                    player.getBoundingBox(),
                    entity -> entity != player && !entity.equals(tagged)
            );
            for (LivingEntity targets : nearbyEntities) {
                applyDamage(player, targets, damage);
            }
        }
    }

    private static void applyDamage(ServerPlayer player, LivingEntity entity, float damage) {
        DamageSource rawDamage = new DamageSource(
                player.level().registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypes.PLAYER_ATTACK),
                entity,
                player,
                player.position()
        );
        entity.hurt(rawDamage, damage);

        Vec3 knockback = player.getKnownMovement().scale(0.5).add(player.getLookAngle().scale(0.1));
        if (knockback.lengthSqr() > 0.25) knockback.normalize().scale(0.5);
        entity.addDeltaMovement(knockback.add(0, 0.1, 0));
    }
}
