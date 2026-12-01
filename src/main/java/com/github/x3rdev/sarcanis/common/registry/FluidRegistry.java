package com.github.x3rdev.sarcanis.common.registry;

import com.github.x3rdev.sarcanis.Sarcanis;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FluidRegistry {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, Sarcanis.MOD_ID);

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> ICHOR = FLUIDS.register("ichor",
            () -> new BaseFlowingFluid.Source(FluidRegistry.ichorProperties()));

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_ICHOR = FLUIDS.register("flowing_ichor",
            () -> new BaseFlowingFluid.Flowing(FluidRegistry.ichorProperties()));

    private static BaseFlowingFluid.Properties ichorProperties() {
        return new BaseFlowingFluid.Properties(FluidTypeRegistry.ICHOR, ICHOR, FLOWING_ICHOR)
                .block(BlockRegistry.ICHOR).bucket(ItemRegistry.ICHOR_BUCKET)
                .slopeFindDistance(2).levelDecreasePerBlock(2).tickRate(20);
    }
}
