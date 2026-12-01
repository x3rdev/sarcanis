package com.github.x3rdev.sarcanis.common.registry;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.block.AmnioticChamber;
import com.github.x3rdev.sarcanis.common.block.AmnioticContainer;
import com.github.x3rdev.sarcanis.common.block.BoneCauldron;
import com.github.x3rdev.sarcanis.common.block.GutSprout;
import com.github.x3rdev.sarcanis.common.block.IchorTreeBranch;
import com.github.x3rdev.sarcanis.common.block.IchorTreePart;
import com.github.x3rdev.sarcanis.common.block.Purifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockRegistry {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, Sarcanis.MOD_ID);

    public static final DeferredHolder<Block, Block> FLESH_BLOCK = BLOCKS.register("flesh_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.8F).sound(SoundType.NYLIUM)));

    public static final DeferredHolder<Block, HalfTransparentBlock> MEMBRANE_BLOCK = BLOCKS.register("membrane_block",
            () -> new HalfTransparentBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.3F).sound(SoundType.SLIME_BLOCK)
                    .noOcclusion().isValidSpawn((state, level, pos, entityType) -> false).isRedstoneConductor((state, level, pos) -> false)
                    .isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));

    public static final DeferredHolder<Block, GutSprout> GUT_SPROUT = BLOCKS.register("gut_sprout",
            () -> new GutSprout(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).noCollission().noOcclusion().instabreak()
                    .sound(SoundType.NETHER_SPROUTS).pushReaction(PushReaction.DESTROY).offsetType(BlockBehaviour.OffsetType.XZ)));

    public static final DeferredHolder<Block, LiquidBlock> ICHOR = BLOCKS.register("ichor",
            () -> new LiquidBlock(FluidRegistry.ICHOR.get(), BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).replaceable().noCollission()
                    .strength(100.0F).pushReaction(PushReaction.DESTROY).noLootTable().liquid().sound(SoundType.EMPTY)));

    public static final DeferredHolder<Block, Block> FLESH_GRASS = BLOCKS.register("flesh_grass",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.8F).sound(SoundType.NYLIUM)));

    public static final DeferredHolder<Block, Block> HEMOSTONE = BLOCKS.register("hemostone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(1.5F).sound(SoundType.STONE)));

    public static final DeferredHolder<Block, RotatedPillarBlock> LIVING_LOG = BLOCKS.register("living_log",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD)));

    public static final DeferredHolder<Block, RotatedPillarBlock> INFECTED_BONE = BLOCKS.register("infected_bone",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(2.0F).sound(SoundType.BONE_BLOCK)));

    public static final DeferredHolder<Block, Block> TRABECULAR_BONE = BLOCKS.register("trabecular_bone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(1.5F).sound(SoundType.BONE_BLOCK)
                    .noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));

    public static final DeferredHolder<Block, AmnioticContainer> AMNIOTIC_CONTAINER = BLOCKS.register("amniotic_container",
            () -> new AmnioticContainer(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(0.6F).sound(SoundType.GLASS).noOcclusion()));

    public static final DeferredHolder<Block, Block> EYES_BLOCK_FLESH = BLOCKS.register("eyes_block_flesh",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(0.8F).sound(SoundType.NYLIUM)));

    public static final DeferredHolder<Block, Block> EYES_BLOCK_STONE = BLOCKS.register("eyes_block_stone",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(1.5F).sound(SoundType.STONE)));

    public static final DeferredHolder<Block, AmnioticChamber> AMNIOTIC_CHAMBER = BLOCKS.register("amniotic_chamber",
            () -> new AmnioticChamber(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.SLIME_BLOCK).noOcclusion()));

    public static final DeferredHolder<Block, BoneCauldron> BONE_CAULDRON = BLOCKS.register("bone_cauldron",
            () -> new BoneCauldron(BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(2.0F).sound(SoundType.BONE_BLOCK).noOcclusion()));

    // everything below needs block properties defined
    public static final DeferredHolder<Block, Purifier> PURIFIER_BLOCK = BLOCKS.register("purifier_block",
            () -> new Purifier(BlockBehaviour.Properties.of()));

    public static final DeferredHolder<Block, IchorTreePart> ICHOR_TREE_TRUNK_BOTTOM = BLOCKS.register("ichor_tree_trunk_bottom",
            () -> new IchorTreePart(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_trunk"));

    public static final DeferredHolder<Block, IchorTreePart> ICHOR_TREE_TRUNK_MIDDLE = BLOCKS.register("ichor_tree_trunk_middle",
            () -> new IchorTreePart(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_trunk"));

    public static final DeferredHolder<Block, IchorTreePart> ICHOR_TREE_TRUNK_TOP = BLOCKS.register("ichor_tree_trunk_top",
            () -> new IchorTreePart(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_trunk"));

    public static final DeferredHolder<Block, IchorTreePart> ICHOR_TREE_RECEPTACLE = BLOCKS.register("ichor_tree_receptacle",
            () -> new IchorTreePart(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_receptacle"));

    public static final DeferredHolder<Block, IchorTreeBranch> ICHOR_TREE_EMPTY_PRODUCER = BLOCKS.register("ichor_tree_empty_producer",
            () -> new IchorTreeBranch(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_branch"));

    public static final DeferredHolder<Block, IchorTreeBranch> ICHOR_TREE_FERTILE_BRANCH = BLOCKS.register("ichor_tree_fertile_branch",
            () -> new IchorTreeBranch(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_branch"));

    public static final DeferredHolder<Block, IchorTreeBranch> ICHOR_TREE_OVERGROWN_BRANCH = BLOCKS.register("ichor_tree_overgrown_branch",
            () -> new IchorTreeBranch(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_branch"));

    public static final DeferredHolder<Block, IchorTreeBranch> ICHOR_TREE_OVERGROWN_FERTILE_BRANCH = BLOCKS.register("ichor_tree_overgrown_fertile_branch",
            () -> new IchorTreeBranch(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).strength(2.0F).sound(SoundType.WOOD).noOcclusion(), "ichor_tree_branch"));

    public static final DeferredHolder<Block, IchorTreePart> ICHOR_TREE_BULB = BLOCKS.register("ichor_tree_bulb",
            () -> new IchorTreePart(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5F).sound(SoundType.NYLIUM).noOcclusion(), "ichor_tree_core"));

    public static final DeferredHolder<Block, IchorTreePart> ICHOR_TREE_FRUIT = BLOCKS.register("ichor_tree_fruit",
            () -> new IchorTreePart(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5F).sound(SoundType.NYLIUM).noOcclusion(), "ichor_tree_fruit_and_vine"));

    public static final DeferredHolder<Block, IchorTreePart> ICHOR_TREE_VINE = BLOCKS.register("ichor_tree_vine",
            () -> new IchorTreePart(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5F).sound(SoundType.NYLIUM).noOcclusion(), "ichor_tree_fruit_and_vine"));
}
