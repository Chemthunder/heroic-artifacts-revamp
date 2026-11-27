package net.the_hero_robot.redemption.impl.util;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.GameMode;
import net.the_hero_robot.redemption.impl.entity.ImmolationFlamesEntity;

/**
 * @author AcoYT
 * @author Chemthunder
 */
public class IkirPowerManager {
    public static void switchGameMode(ServerPlayerEntity player) {
        player.changeGameMode(player.isCreative() ? GameMode.SURVIVAL : GameMode.CREATIVE);
    }

    public static void useImmolation(ServerPlayerEntity player) {
        ServerWorld world = player.getServerWorld();
        ImmolationFlamesEntity flames = new ImmolationFlamesEntity(player, world);

        //flames.setPosition(player.getX(), player.getEyeY() - 0.10000000149011612F, player.getZ());
        flames.setVelocity(player, player.getPitch(), player.getHeadYaw(), 0.0F, 1.25F, 0.2F);

        world.spawnEntity(flames);
    }

    public static boolean isHero(Entity entity) {
        if (!(entity instanceof PlayerEntity player)) return false;
        return FabricLoader.getInstance().isDevelopmentEnvironment() || player.getUuidAsString().equals("ba9c2526-bf12-4705-9051-5886e41aad0d");
    }
}
