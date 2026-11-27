package net.the_hero_robot.arcane_kings.impl.cca.entity;

import net.acoyt.acornlib.api.util.PortingUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.the_hero_robot.arcane_kings.impl.util.KingType;
import net.the_hero_robot.redemption.impl.Redemption;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;
import org.ladysnake.cca.api.v3.component.tick.CommonTickingComponent;

/**
 * @author AcoYT
 */
public class GenericKingComponent implements AutoSyncedComponent, CommonTickingComponent {
    public static final ComponentKey<GenericKingComponent> KEY = ComponentRegistry.getOrCreate(Redemption.id("generic_king"), GenericKingComponent.class);

    private final PlayerEntity player;

    private KingType type = KingType.NONE;
    private static final String TYPE_KEY = "Type";

    public GenericKingComponent(PlayerEntity player) {
        this.player = player;
    }

    public void sync() {
        KEY.sync(player);
    }

    public void tick() {
        //
    }

    public void readFromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        type = PortingUtils.read(TYPE_KEY, KingType.CODEC, nbt, registries).orElse(KingType.NONE);
    }

    public void writeToNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
        PortingUtils.store(TYPE_KEY, KingType.CODEC, type, nbt, registries);
    }

    public KingType getType() {
        return type;
    }

    public void setType(KingType type) {
        this.type = type;
        sync();
    }
}
