package net.the_hero_robot.redemption.impl.networking.c2s;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.the_hero_robot.redemption.impl.Redemption;
import net.the_hero_robot.redemption.impl.util.IkirPowerManager;

/**
 * @author AcoYT
 * @author Chemthunder
 */
public record IkirGameModeSwitchPayload() implements CustomPayload {
    public static final IkirGameModeSwitchPayload INSTANCE = new IkirGameModeSwitchPayload();

    public static final Id<IkirGameModeSwitchPayload> ID = new Id<>(Redemption.id("ikir_switch_gamemode"));

    public static final PacketCodec<RegistryByteBuf, IkirGameModeSwitchPayload> CODEC = PacketCodec.unit(INSTANCE);

    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public static class Receiver implements ServerPlayNetworking.PlayPayloadHandler<IkirGameModeSwitchPayload> {
        public void receive(IkirGameModeSwitchPayload payload, ServerPlayNetworking.Context context) {
            IkirPowerManager.switchGameMode(context.player());
        }
    }
}
