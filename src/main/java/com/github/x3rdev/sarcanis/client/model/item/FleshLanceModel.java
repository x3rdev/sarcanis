package com.github.x3rdev.sarcanis.client.model.item;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.item.FleshLance;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FleshLanceModel extends GeoModel<FleshLance> {
    private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "geo/item/flesh_lance.geo.json");
    private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "textures/item/flesh_lance.png");

    @Override
    public ResourceLocation getModelResource(FleshLance animatable) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(FleshLance animatable) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(FleshLance animatable) {
        return null;
    }
}
