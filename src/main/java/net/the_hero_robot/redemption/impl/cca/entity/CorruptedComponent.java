package net.the_hero_robot.redemption.impl.cca.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.Text;
import net.the_hero_robot.redemption.impl.Redemption;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;
import org.ladysnake.cca.api.v3.component.tick.CommonTickingComponent;

/**
 * @author AcoYT
 */
public class CorruptedComponent implements AutoSyncedComponent, CommonTickingComponent {
    public static final ComponentKey<CorruptedComponent> KEY = ComponentRegistry.getOrCreate(Redemption.id("corrupted"), CorruptedComponent.class);
    private final PlayerEntity player;

    private boolean crowned = false;
    private static final String CROWNED_KEY = "Crowned";

    private int reverseTicks = 0;
    private static final String REVERSE_TICKS_KEY = "ReverseTicks";
    private int cooldown = 0;
    private static final String COOLDOWN_KEY = "Cooldown";

    public CorruptedComponent(PlayerEntity player) {
        this.player = player;
    }

    public void sync() {
        KEY.sync(player);
    }

    public void tick() {
        if (reverseTicks > 0) {
            reverseTicks--;
            if (reverseTicks == 0) {
                sync();
            }
        }

        if (cooldown > 0) {
            cooldown--;
            if (cooldown == 0) {
                sync();

                if (player.isMainPlayer()) {
                    player.sendMessage(Text.translatable("text.redemption.cooldown_end"), true);
                }
            }
        }
    }

    public void serverTick() {
        CommonTickingComponent.super.serverTick();

        if (crowned && !player.hasStatusEffect(StatusEffects.RESISTANCE)) {
            player.addStatusEffect(new StatusEffectInstance(
                    StatusEffects.RESISTANCE,
                    20 * 20, 0,
                    true, false)
            );
        }
    }

    public void readFromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        crowned = nbt.getBoolean(CROWNED_KEY);
        reverseTicks = nbt.getInt(REVERSE_TICKS_KEY);
        cooldown = nbt.getInt(COOLDOWN_KEY);
    }

    public void writeToNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        nbt.putBoolean(CROWNED_KEY, crowned);
        nbt.putInt(REVERSE_TICKS_KEY, reverseTicks);
        nbt.putInt(COOLDOWN_KEY, cooldown);
    }

    public boolean isCrowned() {
        return crowned;
    }

    public void setCrowned(boolean crowned) {
        this.crowned = crowned;
        sync();
    }

    public int getReverseTicks() {
        return reverseTicks;
    }

    public void setReverseTicks(int reverseTicks) {
        this.reverseTicks = reverseTicks;
        sync();
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public void useAbility() {
        reverseTicks = 4 * 20;
        cooldown = 45 * 20;
        sync();
    }

    public static boolean isCrowned(Entity entity) {
        if (!(entity instanceof PlayerEntity player)) return false;
        return KEY.get(player).isCrowned();
    }
}
