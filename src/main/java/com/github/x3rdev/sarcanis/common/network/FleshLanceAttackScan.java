package com.github.x3rdev.sarcanis.common.network;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.item.FleshLance;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record FleshLanceAttackScan(int timeCharged, int rage) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<FleshLanceAttackScan> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "flesh_lance_attack_scan"));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static final StreamCodec<ByteBuf, FleshLanceAttackScan> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT,
            FleshLanceAttackScan::timeCharged,
            ByteBufCodecs.INT,
            FleshLanceAttackScan::rage,
            FleshLanceAttackScan::new
    );

    public static void handleServerBoundPacket(final FleshLanceAttackScan attackInfo, final IPayloadContext context) {
        context.enqueueWork(() -> {
            ServerPlayer player = (ServerPlayer) context.player();
            FleshLance.Dash.ACTIVE_DASHES.add(new FleshLance.Dash(attackInfo.timeCharged(), player.tickCount, player.getStringUUID()));

            player.addDeltaMovement(player.getLookAngle().multiply(1, 0.5, 1).scale(2));
            player.hurtMarked = true;
        });
    }
}
