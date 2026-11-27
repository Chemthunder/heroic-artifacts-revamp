package net.the_hero_robot.redemption.impl.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ProjectileDeflection;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;
import net.the_hero_robot.redemption.impl.index.RNEntities;
import net.the_hero_robot.redemption.impl.index.data.RNDamageTypes;
import net.the_hero_robot.redemption.impl.util.RNUtil;
import org.jetbrains.annotations.Nullable;

/**
 * @author AcoYT
 * @author Chemthunder
 */
public class ImmolationFlamesEntity extends ThrownEntity {
    private static final int MAX_AGE = 300;

    public ImmolationFlamesEntity(EntityType<? extends ThrownEntity> entityType, World world) {
        super(entityType, world);
    }

    public ImmolationFlamesEntity(LivingEntity owner, World world) {
        super(RNEntities.IMMOLATION_FLAMES, owner, world);
    }

    public void initDataTracker(DataTracker.Builder builder) {}

    public void tick() {
        super.tick();

        if (this.getWorld().isClient) {
            for (int i = 0; i < 4; i++) {
                float xOffset = this.random.nextBetween(-10, 10) / 15.0F;
                float yOffset = this.random.nextBetween(-10, 10) / 15.0F;
                float zOffset = this.random.nextBetween(-10, 10) / 15.0F;

                for (int j = 0; j < 5; j++) {
                    this.getWorld().addParticle(
                            ParticleTypes.FLAME,
                            this.getX() + xOffset, this.getY() + yOffset, this.getZ() + zOffset,
                            0.0, 0.025, 0.0
                    );
                }
            }
        }

        for (LivingEntity living : this.getWorld().getEntitiesByClass(LivingEntity.class, this.getBoundingBox().expand(0.2), living -> EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.test(living) && !isOwner(living) && RNUtil.isValidEntityForKill(living))) {
            living.damage(RNDamageTypes.create(living.getWorld(), RNDamageTypes.IMMOLATION, this.getOwner()), Float.MAX_VALUE);
            if (living instanceof PlayerEntity) {
                this.discard();
                break;
            }
        }

        if (this.age >= MAX_AGE) {
            this.discard();
        }
    }

    public boolean hasNoGravity() {
        return true;
    }

    public boolean canUsePortals(boolean allowVehicles) {
        return false;
    }

    public boolean deflect(ProjectileDeflection deflection, @Nullable Entity deflector, @Nullable Entity owner, boolean fromAttack) {
        return false;
    }

    public ProjectileDeflection hitOrDeflect(HitResult hitResult) {
        this.onCollision(hitResult);
        return ProjectileDeflection.NONE;
    }
}
