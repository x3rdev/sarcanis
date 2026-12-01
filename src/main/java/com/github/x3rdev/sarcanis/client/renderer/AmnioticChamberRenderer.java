package com.github.x3rdev.sarcanis.client.renderer;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.block_entity.AmnioticChamberBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import software.bernie.geckolib.cache.object.GeoCube;
import software.bernie.geckolib.cache.object.GeoQuad;
import software.bernie.geckolib.cache.object.GeoVertex;
import software.bernie.geckolib.model.DefaultedBlockGeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class AmnioticChamberRenderer extends GeoBlockRenderer<AmnioticChamberBlockEntity> {

    public AmnioticChamberRenderer(BlockEntityRendererProvider.Context context) {
        super(new DefaultedBlockGeoModel<>(ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "amniotic_chamber")));
    }

    @Override
    public void createVerticesOfQuad(GeoQuad quad, Matrix4f poseState, Vector3f normal, VertexConsumer buffer, int packedLight, int packedOverlay, int colour) {
        Level level = animatable.getLevel();
        Vec3 cameraPos = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        Vector3f center = new Vector3f();
        for (GeoVertex vertex : quad.vertices()) {
            center.add(vertex.position());
        }
        poseState.transformPosition(center.div(quad.vertices().length));

        for (GeoVertex vertex : quad.vertices()) {
            Vector3f position = poseState.transformPosition(new Vector3f(vertex.position()));
            Vector3f sample = new Vector3f(position).lerp(center, 0.01F).add(new Vector3f(normal).mul(0.01F));
            int light = LevelRenderer.getLightColor(level, BlockPos.containing(cameraPos.add(sample.x(), sample.y(), sample.z())));

            buffer.addVertex(position.x(), position.y(), position.z(), colour, vertex.texU(),
                    vertex.texV(), packedOverlay, light, normal.x(), normal.y(), normal.z());
        }
    }

    @Override
    public RenderType getRenderType(AmnioticChamberBlockEntity animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent(texture);
    }

    @Override
    public AABB getRenderBoundingBox(AmnioticChamberBlockEntity blockEntity) {
        return new AABB(blockEntity.getBlockPos()).inflate(4); //TODO bound this
    }
}
