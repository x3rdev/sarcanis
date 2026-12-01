package com.github.x3rdev.sarcanis.common.block;

import com.github.x3rdev.sarcanis.common.block_entity.BoneCauldronBlockEntity;
import com.github.x3rdev.sarcanis.common.registry.BlockEntityRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class BoneCauldron extends Block implements EntityBlock {
    private static final VoxelShape SHAPE = Shapes.join(Shapes.block(), Shapes.or(
            box(2.0D, 4.0D, 2.0D, 14.0D, 16.0D, 14.0D),
            box(4.0D, 0.0D, 0.0D, 12.0D, 3.0D, 16.0D),
            box(0.0D, 0.0D, 4.0D, 16.0D, 3.0D, 12.0D)), BooleanOp.ONLY_FIRST);

    public BoneCauldron(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new BoneCauldronBlockEntity(blockPos, blockState);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return BlockEntityRegistry.createTicker(type, BlockEntityRegistry.BONE_CAULDRON_BLOCK_ENTITY.get(), BoneCauldronBlockEntity::tick);
    }
}
