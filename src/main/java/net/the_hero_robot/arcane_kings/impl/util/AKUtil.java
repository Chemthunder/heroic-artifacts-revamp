package net.the_hero_robot.arcane_kings.impl.util;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.the_hero_robot.arcane_kings.impl.cca.entity.GenericKingComponent;

/**
 * @author AcoYT
 */
public class AKUtil {
    public static boolean isKingType(Entity entity, KingType type) {
        if (!(entity instanceof PlayerEntity player)) return false;
        return FabricLoader.getInstance().isDevelopmentEnvironment() || GenericKingComponent.KEY.get(player).getType() == type;
    }
}
