package com.github.x3rdev.sarcanis.common.registry;

import com.github.x3rdev.sarcanis.Sarcanis;
import com.github.x3rdev.sarcanis.common.item.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, Sarcanis.MOD_ID);

    public static final DeferredHolder<Item, Item> BONE_SYRINGE_EMPTY = ITEMS.register("bone_syringe_empty",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Item> BONE_SYRINGE_BLOOD = ITEMS.register("bone_syringe_blood",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Item> BONE_SYRINGE_ICHOR = ITEMS.register("bone_syringe_ichor",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Item> BONE_NEEDLE = ITEMS.register("bone_needle",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> BONE_SHARD = ITEMS.register("bone_shard",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> INFECTED_FLESH = ITEMS.register("infected_flesh",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> TWISTED_BONE = ITEMS.register("twisted_bone",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SINEW_STRAND = ITEMS.register("sinew_strand",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> MUCOUS_MEMBRANE = ITEMS.register("mucous_membrane",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SHARP_BONE = ITEMS.register("sharp_bone",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> GLIAL_MASS = ITEMS.register("glial_mass",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> SYMBIOTIC_TUMOR = ITEMS.register("symbiotic_tumor",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> TWITCHING_LEG = ITEMS.register("twitching_leg",
            () -> new Item(new Item.Properties()));
    public static final DeferredHolder<Item, Item> AMORPHOUS_FLESH = ITEMS.register("amorphous_flesh",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.3F).build())));
    public static final DeferredHolder<Item, Item> COOKED_AMORPHOUS_FLESH = ITEMS.register("cooked_amorphous_flesh",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build())));
    public static final DeferredHolder<Item, Item> MOSQUITO_SPAWN_EGG = ITEMS.register("mosquito_spawn_egg",
            () -> new DeferredSpawnEggItem(EntityRegistry.MOSQUITO, 0x4A1F1A, 0xD9822B, new Item.Properties()));
    public static final DeferredHolder<Item, Item> BIOPHAGE_SPAWN_EGG = ITEMS.register("biophage_spawn_egg",
            () -> new DeferredSpawnEggItem(EntityRegistry.BIOPHAGE, 0xE8C9A0, 0x7A1E1E, new Item.Properties()));
    public static final DeferredHolder<Item, BucketItem> ICHOR_BUCKET = ITEMS.register("ichor_bucket",
            () -> new BucketItem(FluidRegistry.ICHOR.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final DeferredHolder<Item, Dagger> TEST_DAGGER = ITEMS.register("test_dagger",
            () -> new Dagger(new Item.Properties().stacksTo(1), 3, 15D, 10D));
    public static final DeferredHolder<Item, IchorRailgun> ICHOR_RAILGUN = ITEMS.register("ichor_railgun", () ->
            new IchorRailgun(new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Bioplasma> BIOPLASMA = ITEMS.register("bioplasma", () ->
            new Bioplasma(new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, Item> BIOPLASMA_AMMO = ITEMS.register("bioplasma_ammo", () ->
            new Item(new Item.Properties()));
    public static final DeferredHolder<Item, FleshLance> FLESH_LANCE = ITEMS.register("flesh_lance",
            () -> new FleshLance(new Item.Properties().stacksTo(1).attributes(FleshLance.createAttributes())));

    public static final DeferredHolder<Item, FleshFishingRod> FLESH_FISHING_ROD = ITEMS.register("flesh_fishing_rod",
            () -> new FleshFishingRod(new Item.Properties().stacksTo(1)));
    public static final DeferredHolder<Item, FleshWrench> FLESH_WRENCH = ITEMS.register("flesh_wrench",
            () -> new FleshWrench(new Item.Properties().stacksTo(1)));

    public static class ModItemTab {

        public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Sarcanis.MOD_ID);

        public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SARCANIS_ITEM_TAB = CREATIVE_MODE_TABS.register("main", () -> CreativeModeTab.builder()
                .icon(ItemRegistry.INFECTED_FLESH.get()::getDefaultInstance)
                .title(Component.translatable("itemGroup." + Sarcanis.MOD_ID))
                .displayItems((displayParameters, output) -> {
                    ItemRegistry.ITEMS.getEntries().forEach(itemRegistryObject -> output.accept(itemRegistryObject.get()));
                    BlockItemRegistry.BLOCK_ITEMS.getEntries().forEach(itemRegistryObject -> output.accept(itemRegistryObject.get()));
                })
                .build());
    }
}
