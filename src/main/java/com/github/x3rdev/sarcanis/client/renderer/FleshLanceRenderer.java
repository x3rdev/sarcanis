package com.github.x3rdev.sarcanis.client.renderer;

import com.github.x3rdev.sarcanis.client.model.item.FleshLanceModel;
import com.github.x3rdev.sarcanis.common.item.FleshLance;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class FleshLanceRenderer extends GeoItemRenderer<FleshLance> {
    public FleshLanceRenderer() {
        super(new FleshLanceModel());
    }
}
