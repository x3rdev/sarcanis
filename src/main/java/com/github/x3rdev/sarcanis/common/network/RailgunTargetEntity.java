package com.github.x3rdev.sarcanis.common.network;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.item.IchorRailgun;
import com.github.x3rdev.sarcanis.common.utility.RayCastPicker;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.joml.Vector3f;

import java.util.UUID;

public record RailgunTargetEntity(String targetUUID, Vector3f targetPos) implements CustomPacketPayload {
    public RailgunTargetEntity(String targetUUID, Vec3 pos) {
        this(targetUUID, new Vector3f((float) pos.x, (float) pos.y, (float) pos.z));
    }

    public static final CustomPacketPayload.Type<RailgunTargetEntity> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "railgun_target_entity_uuid"));

    public static final StreamCodec<ByteBuf, RailgunTargetEntity> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8,
            RailgunTargetEntity::targetUUID,
            ByteBufCodecs.VECTOR3F,
            RailgunTargetEntity::targetPos,
            RailgunTargetEntity::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleServerBoundPacket(final RailgunTargetEntity targetEntity, final IPayloadContext context) {
        context.enqueueWork(() -> {
            Player player = context.player();
            Vec3 targetPos = new Vec3(targetEntity.targetPos);
            ServerLevel world = player.getServer().getLevel(player.level().dimension());
            LivingEntity entity;
            try {
                entity = (LivingEntity) world.getEntity(UUID.fromString(targetEntity.targetUUID));
                // only executes if an entity exists with the supplied UUID
                ItemStack item = player.getMainHandItem();
                if (item.getItem() instanceof IchorRailgun railgun) {
                    if (player.getCooldowns().isOnCooldown(railgun)) return;
                    // should probably create a custom DamageType to give bonus resistances to projectile protection
                    DamageSource rawDamage = new DamageSource(
                            player.level().registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypes.GENERIC),
                            entity,
                            player,
                            player.position()
                    );
                    entity.hurt(rawDamage, railgun.calculateDamage(entity));
                }
            } catch (IllegalArgumentException ignored) {}

            player.getCooldowns().addCooldown(player.getItemInHand(InteractionHand.MAIN_HAND).getItem(), IchorRailgun.RAILGUN_COOLDOWN);
            PacketDistributor.sendToPlayersInDimension(world, new ParticleBroadcast(player.getEyePosition(), targetPos));
        });
    }

    // might want to move hitscan logic to server-side later on
    private HitResult validateTarget(Player player, Entity cameraEntity, float delta) {
        return RayCastPicker.unboundedRayCast(player, delta, cameraEntity, IchorRailgun.RAILGUN_RANGE);
    }
}
