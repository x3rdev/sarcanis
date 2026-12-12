package com.github.x3rdev.sarcanis.common.entity.projectile;

import com.github.x3rdev.sarcanis.common.registry.EntityRegistry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.IEntityWithComplexSpawn;
import net.neoforged.neoforge.event.EventHooks;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

public class BioplasmaProjectile extends Projectile implements GeoEntity, IEntityWithComplexSpawn {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public float xRot;
    public float yRot;
    public float momentum = 5.0f;
    public float damage = 7.0f;

    public BioplasmaProjectile(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }

    public BioplasmaProjectile(Level level, LivingEntity source) {
        this(EntityRegistry.PROJECTILE_BIOPLASMA.get(), level);
        this.setOwner(source);
        this.setNoGravity(true);

        Vec3 rotVec = source.getLookAngle();
        this.setPos(source.getEyePosition().add(0, -0.25, 0));
        this.setDeltaMovement(rotVec);
        this.xRot = source.getXRot();
        this.yRot = source.getYRot();
        this.setRot(yRot, xRot);
    }

    public float getFixedXRot() {
        return this.xRot;
    }

    public float getFixedYRot() {
        return this.yRot;
    }

    @Override
    public void tick() {
        super.tick();

        HitResult hitresult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hitresult.getType() != HitResult.Type.MISS && !EventHooks.onProjectileImpact(this, hitresult)) {
            this.hitTargetOrDeflectSelf(hitresult);
        }

        this.checkInsideBlocks();
        Vec3 vec3 = this.getDeltaMovement();
        double d0 = this.getX() + vec3.x;
        double d1 = this.getY() + vec3.y;
        double d2 = this.getZ() + vec3.z;
        this.updateRotation();
        float f;
        if (this.isInWater()) {
            for(int i = 0; i < 4; ++i) {
                float f1 = 0.25F;
                this.level().addParticle(ParticleTypes.BUBBLE, d0 - vec3.x * (double)0.25F, d1 - vec3.y * (double)0.25F, d2 - vec3.z * (double)0.25F, vec3.x, vec3.y, vec3.z);
            }

            f = 0.8F;
        } else {
            f = 0.99F;
        }

        this.setDeltaMovement(vec3.scale(f));
        this.applyGravity();
        this.setPos(d0, d1, d2);

        double[] rand = new double[3];
        for (int i = 0; i < 3; i++) {
            rand[i] = Math.random()/20;
        }
        if (this.level().isClientSide) this.level().addParticle(ParticleTypes.DUST_PLUME, this.getX(), this.getY(), this.getZ(), rand[0], rand[1], rand[2]);
    }

    @Override
    protected void updateRotation() {
        // do not update rotation
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        entity.hurt(this.damageSources().thrown(this, this.getOwner()), damage);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        buffer.writeFloat(this.xRot);
        buffer.writeFloat(this.yRot);
    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf buffer) {
        this.xRot = buffer.readFloat();
        this.yRot = buffer.readFloat();
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("xRot", xRot);
        tag.putFloat("yRot", yRot);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        xRot = tag.getFloat("xRot");
        yRot = tag.getFloat("yRot");
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
