package net.the_hero_robot.redemption.impl.cca.entity;

import com.nitron.nitrogen.util.interfaces.ScreenShaker;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.the_hero_robot.redemption.impl.Redemption;
import net.the_hero_robot.redemption.impl.cca.entity.flash.JudgementFlashComponent;
import net.the_hero_robot.redemption.impl.index.RNItems;
import net.the_hero_robot.redemption.impl.index.RNSounds;
import net.the_hero_robot.redemption.impl.index.data.RNDamageTypes;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;
import org.ladysnake.cca.api.v3.component.tick.CommonTickingComponent;

/**
 * @author AcoYT
 * @author Chemthunder
 */
public class JudgementComponent implements AutoSyncedComponent, CommonTickingComponent {
    public static final ComponentKey<JudgementComponent> KEY = ComponentRegistry.getOrCreate(Redemption.id("judgement"), JudgementComponent.class);
    private final PlayerEntity player;

    private boolean judgement = false;
    private static final String JUDGEMENT_KEY = "Judgement";

    private int monologueTicks = 0;
    private static final String MONOLOGUE_TICKS_KEY = "MonologueTicks";

    public JudgementComponent(PlayerEntity player) {
        this.player = player;
    }

    public void sync() {
        KEY.sync(player);
    }

    public void tick() {
        if (monologueTicks > 0) {
            monologueTicks--;
            if (player.getWorld() instanceof ServerWorld serverWorld) {
                Vec3d pos = player.getPos();

                serverWorld.spawnParticles(
                        ParticleTypes.SCULK_SOUL,
                        pos.x, pos.y, pos.z,
                        1,
                        0.3F, 0.6F, 0.3F,
                        0.03F
                );
            }

            if (monologueTicks == 0) {
                sync();
                beginKillAnim(player.getWorld());
            }
        }
    }

    public void readFromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        judgement = nbt.getBoolean(JUDGEMENT_KEY);
        monologueTicks = nbt.getInt(MONOLOGUE_TICKS_KEY);
    }

    public void writeToNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        nbt.putBoolean(JUDGEMENT_KEY, judgement);
        nbt.putInt(MONOLOGUE_TICKS_KEY, monologueTicks);
    }

    public void beginKillAnim(World world) {
        if (world instanceof ServerWorld serverWorld) {
            Vec3d pos = player.getPos();

            player.dropStack(RNItems.COURT_GLASS.getDefaultStack());
            player.setInvulnerable(false);
            player.damage(RNDamageTypes.create(world, RNDamageTypes.DESCEND), Float.MAX_VALUE);

            serverWorld.spawnParticles(
                    ParticleTypes.SOUL,
                    pos.x, pos.y, pos.z,
                    75,
                    0.3F, 0.6F, 0.3F,
                    0.5F
            );
            serverWorld.spawnParticles(
                    ParticleTypes.END_ROD,
                    pos.x, pos.y, pos.z,
                    75,
                    0.3F, 0.6F, 0.3F,
                    0.5F
            );

            for (ServerPlayerEntity serverPlayer : serverWorld.getPlayers()) {
                if (serverPlayer instanceof ScreenShaker screenShaker) {
                    screenShaker.addScreenShake(10, 2);
                    JudgementFlashComponent.KEY.get(serverPlayer).setFlashTicks(20);
                }

                serverPlayer.playSoundToPlayer(
                        RNSounds.EVENT_JUDGE_DEATH, SoundCategory.PLAYERS,
                        1.0F, 1.0F
                );

                serverPlayer.playSoundToPlayer(
                        RNSounds.EVENT_PING, SoundCategory.PLAYERS,
                        1.0F, 1.0F
                );

                serverPlayer.playSoundToPlayer(
                        RNSounds.EVENT_SONAR_PING, SoundCategory.PLAYERS,
                        1.0F, 1.0F
                );
            }
        }
    }

    public boolean isJudgement() {
        return judgement;
    }

    public void setJudgement(boolean judgement) {
        this.judgement = judgement;
        sync();
    }

    public int getMonologueTicks() {
        return monologueTicks;
    }

    public void setMonologueTicks(int monologueTicks) {
        this.monologueTicks = monologueTicks;
        sync();
    }

    public static boolean isJudgement(Entity entity) {
        if (!(entity instanceof PlayerEntity player)) return false;
        return KEY.get(player).isJudgement();
    }
}
