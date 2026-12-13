package com.github.x3rdev.sarcanis.common.utility;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

public class RayCastPicker {
    public static HitResult unboundedHitCast(Player player, float partialTicks, Entity cameraEntity, double castRange) {
        return unboundedRayCast(player, partialTicks, cameraEntity, castRange, ClipContext.Block.COLLIDER);
    }

    public static HitResult unboundedSelectCast(Player player, float partialTicks, Entity cameraEntity, double castRange) {
        return unboundedRayCast(player, partialTicks, cameraEntity, castRange, ClipContext.Block.OUTLINE);
    }

    public static HitResult unboundedRayCast(Player player, float partialTicks, Entity cameraEntity, double castRange, ClipContext.Block clipContext) {
        Level level = player.level();
        Vec3 pos1 = player.getEyePosition(partialTicks);
        Vec3 pos2 = pos1.add(player.getViewVector(partialTicks).scale(castRange));
        BlockHitResult blockRayCast = level.clip(new ClipContext(pos1, pos2,  clipContext, ClipContext.Fluid.NONE, player));
        EntityHitResult entityRayCast = pick(cameraEntity, player.blockInteractionRange(), castRange, partialTicks);
        Vec3 blockDistance = blockRayCast.getLocation().subtract(pos1);
        Vec3 entityDistance = entityRayCast == null ? new Vec3(castRange + 1, 0, 0) : entityRayCast.getLocation().subtract(pos1);
        boolean compare = blockDistance.distanceTo(Vec3.ZERO) > entityDistance.distanceTo(Vec3.ZERO);
        return compare ? entityRayCast : blockRayCast;
    }

    // copied from GameRenderer class
    public static EntityHitResult pick(Entity entity, double blockInteractionRange, double entityInteractionRange, float partialTick) {
        double d0 = Math.max(blockInteractionRange, entityInteractionRange);
        double d1 = Mth.square(d0);
        Vec3 vec3 = entity.getEyePosition(partialTick);

        Vec3 vec31 = entity.getViewVector(partialTick);
        Vec3 vec32 = vec3.add(vec31.x * d0, vec31.y * d0, vec31.z * d0);
        AABB aabb = entity.getBoundingBox().expandTowards(vec31.scale(d0)).inflate(1.0, 1.0, 1.0);
        return ProjectileUtil.getEntityHitResult(
                entity, vec3, vec32, aabb, p_234237_ -> !p_234237_.isSpectator() && p_234237_.isPickable(), d1
        );
    }
}
