package net.the_hero_robot.redemption.impl.networking.c2s;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.sound.SoundCategory;
import net.the_hero_robot.redemption.impl.Redemption;
import net.the_hero_robot.redemption.impl.cca.entity.CorruptedComponent;
import net.the_hero_robot.redemption.impl.index.RNSounds;

/**
 * @author AcoYT
 */
public record EnableDefensePayload() implements CustomPayload {
    public static final EnableDefensePayload INSTANCE = new EnableDefensePayload();

    public static final Id<EnableDefensePayload> ID = new Id<>(Redemption.id("enable_thorns"));

    public static final PacketCodec<RegistryByteBuf, EnableDefensePayload> CODEC = PacketCodec.unit(INSTANCE);

    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public static class Receiver implements ServerPlayNetworking.PlayPayloadHandler<EnableDefensePayload> {
        public void receive(EnableDefensePayload payload, ServerPlayNetworking.Context context) {
            PlayerEntity player = context.player();

            CorruptedComponent.KEY.get(player).setReverseTicks(3 * 60);
            player.getEntityWorld().playSound(
                    null,
                    player.getX(), player.getY(), player.getZ(),
                    RNSounds.EVENT_ENABLE_DEFENSE, SoundCategory.PLAYERS
            );
        }
    }
}
