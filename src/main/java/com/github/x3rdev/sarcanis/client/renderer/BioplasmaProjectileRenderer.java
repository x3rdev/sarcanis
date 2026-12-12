package com.github.x3rdev.sarcanis.client.renderer;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.entity.projectile.BioplasmaProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class BioplasmaProjectileRenderer extends GeoEntityRenderer<BioplasmaProjectile> {

    public BioplasmaProjectileRenderer(EntityRendererProvider.Context context) {
        super(context, new DefaultedEntityGeoModel<>(ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "projectile_bioplasma")));
        this.renderLayers.addLayer(new AutoGlowingGeoLayer<>(this));
    }

    @Override
    public void applyRotations(BioplasmaProjectile entity, PoseStack poseStack, float age, float yaw, float partialTicks, float scale) {
        poseStack.translate(0.0D, entity.getBbHeight() * 0.25D, 0.0D);

        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entity.getFixedYRot()));
        poseStack.mulPose(Axis.XP.rotationDegrees(-entity.getFixedXRot()));
    }

    @Override
    public @Nullable RenderType getRenderType(BioplasmaProjectile animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent(texture);
    }
}
