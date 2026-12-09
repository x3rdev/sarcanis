package com.github.x3rdev.sarcanis.common.item;

import com.github.x3rdev.sarcanis.common.network.RailgunTargetEntity;
import com.github.x3rdev.sarcanis.common.utility.RayCastPicker;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public class IchorRailgun extends Item {
    public static final int RAILGUN_DAMAGE = 10;
    public static final int RAILGUN_COOLDOWN = 100; // attack cooldown in ticks
    public static final int RAILGUN_RANGE = 80;

    public IchorRailgun(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack item = player.getItemInHand(hand);
        if (!level.isClientSide() || hand != InteractionHand.MAIN_HAND) return InteractionResultHolder.pass(item);

        String entityUUID = "";
        Vec3 pos2 = Vec3.ZERO;
        Minecraft instance = Minecraft.getInstance();
        float delta = instance.getTimer().getGameTimeDeltaTicks();
        HitResult hitResult = RayCastPicker.unboundedRayCast(instance.player, delta, instance.getCameraEntity(), RAILGUN_RANGE);
        if (hitResult instanceof EntityHitResult result) {
            Entity entity = result.getEntity();
            if (entity instanceof LivingEntity) entityUUID = entity.getUUID().toString();
        }

        pos2 = hitResult.getLocation();
        PacketDistributor.sendToServer(new RailgunTargetEntity(entityUUID, pos2));
        return InteractionResultHolder.pass(player.getMainHandItem());
    }

    public float calculateDamage(LivingEntity entity) {
        float armor = entity.getArmorValue();
        return RAILGUN_DAMAGE * (1 - armor / (20 + armor)); // damage reduced to 1/2 at 20 armor and 1/3 at 40 armor
    }
}
