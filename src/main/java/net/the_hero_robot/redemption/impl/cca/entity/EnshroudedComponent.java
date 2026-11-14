package net.the_hero_robot.redemption.impl.cca.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.the_hero_robot.redemption.impl.Redemption;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;
import org.ladysnake.cca.api.v3.component.tick.CommonTickingComponent;

/**
 * @author AcoYT
 * @author Chemthunder
 */
public class EnshroudedComponent implements AutoSyncedComponent, CommonTickingComponent {
    public static final ComponentKey<EnshroudedComponent> KEY = ComponentRegistry.getOrCreate(Redemption.id("enshrouded"), EnshroudedComponent.class);
    private final PlayerEntity player;

    private boolean shrouded = false;
    private static final String SHROUDED_KEY = "Shrouded";

    private int cooldown = 0;
    private static final String COOLDOWN_KEY = "Cooldown";

    public EnshroudedComponent(PlayerEntity player) {
        this.player = player;
    }

    public void sync() {
        KEY.sync(player);
    }

    public void tick() {
        if (cooldown > 0) {
            cooldown--;
            if (cooldown == 0) {
                sync();
            }
        }
    }

    public void readFromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        shrouded = nbt.getBoolean(SHROUDED_KEY);
        cooldown = nbt.getInt(COOLDOWN_KEY);
    }

    public void writeToNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        nbt.putBoolean(SHROUDED_KEY, shrouded);
        nbt.putInt(COOLDOWN_KEY, cooldown);
    }

    public boolean isShrouded() {
        return shrouded;
    }

    public void setShrouded(boolean shrouded) {
        this.shrouded = shrouded;
        sync();
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
        sync();
    }

    public void set(boolean shrouded, int cooldown) {
        this.shrouded = shrouded;
        this.cooldown = cooldown;
        sync();
    }

    public static boolean isShrouded(Entity entity) {
        if (!(entity instanceof PlayerEntity player)) return false;
        return KEY.get(player).isShrouded();
    }
}
