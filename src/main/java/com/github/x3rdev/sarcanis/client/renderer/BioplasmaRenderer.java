package com.github.x3rdev.sarcanis.client.renderer;

import com.github.x3rdev.sarcanis.client.model.item.BioplasmaModel;
import com.github.x3rdev.sarcanis.common.item.Bioplasma;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class BioplasmaRenderer extends GeoItemRenderer<Bioplasma> {
    public BioplasmaRenderer() {
        super(new BioplasmaModel());
    }
}
