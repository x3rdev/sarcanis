package com.github.x3rdev.sarcanis.client.model.item;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.item.Bioplasma;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BioplasmaModel extends GeoModel<Bioplasma> {
    private final ResourceLocation model = ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "geo/item/bioplasma.geo.json");
    private final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(Sarcanis.MOD_ID, "textures/item/bioplasma.png");

    @Override
    public ResourceLocation getModelResource(Bioplasma animatable) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(Bioplasma animatable) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(Bioplasma animatable) {
        return null;
    }
}
