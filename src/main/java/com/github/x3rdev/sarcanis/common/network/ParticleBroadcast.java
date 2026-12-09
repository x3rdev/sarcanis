package com.github.x3rdev.sarcanis.common.network;

import com.github.x3rdev.sarcanis.Sarcanis;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public record ParticleBroadcast(Vector3f pos1, Vector3f pos2) implements CustomPacketPayload {
    public ParticleBroadcast(Vec3 pos1, Vec3 pos2) {
        this(new Vector3f((float) pos1.x, (float) pos1.y, (float) pos1.z),  new Vector3f((float) pos2.x, (float) pos2.y, (float) pos2.z));
    }

    public static final CustomPacketPayload.Type<ParticleBroadcast> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "railgun_particle_broadcast"));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static final StreamCodec<ByteBuf, ParticleBroadcast> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VECTOR3F,
            ParticleBroadcast::pos1,
            ByteBufCodecs.VECTOR3F,
            ParticleBroadcast::pos2,
            ParticleBroadcast::new
    );

    public static void handleClientBoundPacket(final ParticleBroadcast particles, final IPayloadContext context) {
        context.enqueueWork(() -> {
            Vec3 pos1 = new Vec3(particles.pos1);
            Vec3 targetPos = new Vec3(particles.pos2);
            Player player = context.player();
            interpolateParticles(pos1, targetPos).forEach(
                    particle -> player.level().addParticle(ParticleTypes.POOF, particle.x, particle.y, particle.z, 0, 0, 0)
            );
        });
    }

    private static List<Vec3> interpolateParticles(Vec3 pos1, Vec3 pos2) {
        List<Vec3> list = new ArrayList<>();
        int particleCount = (int) Math.floor(pos1.distanceTo(pos2)) * 2;
        if  (particleCount == 0) {
            list.add(pos1);
            list.add(pos2);
            return list;
        }
        for (int i = 0; i <= particleCount; i++) {
            Vec3 increment = pos2.subtract(pos1).scale((double) i / particleCount);
            list.add(pos1.add(increment));
        }
        return list;
    }
}
