package com.github.x3rdev.sarcanis.common.block_entity;

import com.github.x3rdev.sarcanis.common.registry.BlockEntityRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class AmnioticChamberBlockEntity extends BlockEntity implements GeoBlockEntity {
    private static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("animation");

    private BlockPos controller_pos;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public AmnioticChamberBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntityRegistry.AMNIOTIC_CHAMBER.get(), pos, state);
    }

    public boolean isController() {
        return controller_pos == null;
    }

    public void markAsController() {
        controller_pos = null;
    }

    public void setControllerPos(BlockPos controller_pos) {
        this.controller_pos = controller_pos;
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if(tag.contains("controller_pos")) {
            controller_pos = BlockPos.CODEC.parse(NbtOps.INSTANCE, tag.get("controller_pos")).getOrThrow();
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if(controller_pos != null) {
            tag.put("controller_pos", BlockPos.CODEC.encodeStart(NbtOps.INSTANCE, controller_pos).getOrThrow());
        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "idle", 0, state -> state.setAndContinue(IDLE_ANIM)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
