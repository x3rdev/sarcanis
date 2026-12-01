package com.github.x3rdev.sarcanis.client;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.client.renderer.AmnioticChamberRenderer;
import com.github.x3rdev.sarcanis.client.renderer.BiophageRenderer;
import com.github.x3rdev.sarcanis.client.renderer.DaggerEntityRenderer;
import com.github.x3rdev.sarcanis.client.renderer.IchorTreePartRenderer;
import com.github.x3rdev.sarcanis.client.renderer.MosquitoRenderer;
import com.github.x3rdev.sarcanis.common.registry.BlockEntityRegistry;
import com.github.x3rdev.sarcanis.common.registry.EntityRegistry;
import com.github.x3rdev.sarcanis.common.registry.FluidRegistry;
import com.github.x3rdev.sarcanis.common.registry.FluidTypeRegistry;
import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.joml.Vector3f;

public class ClientEvents {

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityRegistry.MOSQUITO.get(), MosquitoRenderer::new);
        event.registerEntityRenderer(EntityRegistry.BIOPHAGE.get(), BiophageRenderer::new);
        event.registerEntityRenderer(EntityRegistry.DAGGER_ENTITY.get(), DaggerEntityRenderer::new);
        event.registerBlockEntityRenderer(BlockEntityRegistry.ICHOR_TREE_PART.get(), IchorTreePartRenderer::new);
        event.registerBlockEntityRenderer(BlockEntityRegistry.AMNIOTIC_CHAMBER.get(), AmnioticChamberRenderer::new);
    }

    @SubscribeEvent
    public static void clientSetup(final FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(FluidRegistry.ICHOR.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(FluidRegistry.FLOWING_ICHOR.get(), RenderType.translucent());
    }

    @SubscribeEvent
    public static void registerClientExtensions(final RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "block/ichor");
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "block/ichor_flow");
            }

            @Override
            public ResourceLocation getOverlayTexture() {
                return ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "block/ichor_overlay");
            }

            @Override
            public ResourceLocation getRenderOverlayTexture(Minecraft mc) {
                return ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "textures/misc/in_ichor.png");
            }

            @Override
            public Vector3f modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance,
                                           float darkenWorldAmount, Vector3f fluidFogColor) {
                return new Vector3f(0.85F, 0.45F, 0.10F);
            }

            @Override
            public void modifyFogRender(Camera camera, FogRenderer.FogMode mode, float renderDistance, float partialTick,
                                        float nearDistance, float farDistance, FogShape shape) {
                RenderSystem.setShaderFogStart(0.25F);
                RenderSystem.setShaderFogEnd(5.0F);
            }
        }, FluidTypeRegistry.ICHOR.get());
    }
}
