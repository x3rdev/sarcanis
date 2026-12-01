package com.github.x3rdev.sarcanis.common.datagen;

import com.github.x3rdev.sarcanis.common.registry.BlockRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class SarcanisLootTableProvider extends LootTableProvider {

    public SarcanisLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Set.of(), List.of(
                new SubProviderEntry(SarcanisBlockSubProvider::new, LootContextParamSets.BLOCK)
        ), registries);
    }

    private static class SarcanisBlockSubProvider extends BlockLootSubProvider {

        protected SarcanisBlockSubProvider(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return BlockRegistry.BLOCKS.getEntries().stream()
                    .map(blockDeferredHolder -> ((Block) blockDeferredHolder.get())).toList();
        }

        @Override
        protected void generate() {
            dropSelf(BlockRegistry.FLESH_BLOCK.get());
            dropSelf(BlockRegistry.MEMBRANE_BLOCK.get());
            dropSelf(BlockRegistry.GUT_SPROUT.get());
            dropSelf(BlockRegistry.FLESH_GRASS.get());
            dropSelf(BlockRegistry.HEMOSTONE.get());
            dropSelf(BlockRegistry.LIVING_LOG.get());
            dropSelf(BlockRegistry.INFECTED_BONE.get());
            dropSelf(BlockRegistry.TRABECULAR_BONE.get());
            dropSelf(BlockRegistry.AMNIOTIC_CONTAINER.get());
            dropSelf(BlockRegistry.EYES_BLOCK_FLESH.get());
            dropSelf(BlockRegistry.EYES_BLOCK_STONE.get());
            dropSelf(BlockRegistry.AMNIOTIC_CHAMBER.get());
            dropSelf(BlockRegistry.PURIFIER_BLOCK.get());
            dropSelf(BlockRegistry.BONE_CAULDRON.get());
            dropSelf(BlockRegistry.ICHOR_TREE_TRUNK_BOTTOM.get());
            dropSelf(BlockRegistry.ICHOR_TREE_TRUNK_MIDDLE.get());
            dropSelf(BlockRegistry.ICHOR_TREE_TRUNK_TOP.get());
            dropSelf(BlockRegistry.ICHOR_TREE_RECEPTACLE.get());
            dropSelf(BlockRegistry.ICHOR_TREE_EMPTY_PRODUCER.get());
            dropSelf(BlockRegistry.ICHOR_TREE_FERTILE_BRANCH.get());
            dropSelf(BlockRegistry.ICHOR_TREE_OVERGROWN_BRANCH.get());
            dropSelf(BlockRegistry.ICHOR_TREE_OVERGROWN_FERTILE_BRANCH.get());
            dropSelf(BlockRegistry.ICHOR_TREE_BULB.get());
            dropSelf(BlockRegistry.ICHOR_TREE_FRUIT.get());
            dropSelf(BlockRegistry.ICHOR_TREE_VINE.get());
        }
    }
}
