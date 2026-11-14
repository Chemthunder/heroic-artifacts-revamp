package net.the_hero_robot.redemption.impl.cca.entity.flash;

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
public class JudgementFlashComponent implements AutoSyncedComponent, CommonTickingComponent {
    public static final ComponentKey<JudgementFlashComponent> KEY = ComponentRegistry.getOrCreate(Redemption.id("judge_flash"), JudgementFlashComponent.class);
    private final PlayerEntity player;

    private int flashTicks = 0;
    private static final String FLASH_TICKS_KEY = "FlashTicks";

    public JudgementFlashComponent(PlayerEntity player) {
        this.player = player;
    }

    public void sync() {
        KEY.sync(player);
    }

    public void readFromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        flashTicks = nbt.getInt(FLASH_TICKS_KEY);
    }

    public void writeToNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        nbt.putInt(FLASH_TICKS_KEY, flashTicks);
    }

    public void tick() {
        if (flashTicks > 0) {
            flashTicks--;
            if (flashTicks == 0) {
                sync();
            }
        }
    }

    public int getFlashTicks() {
        return flashTicks;
    }

    public void setFlashTicks(int flashTicks) {
        this.flashTicks = flashTicks;
        sync();
    }
}
