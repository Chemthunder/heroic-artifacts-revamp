package net.the_hero_robot.redemption.impl.networking.c2s;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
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
            ServerPlayerEntity player = context.player();

            CorruptedComponent component = CorruptedComponent.KEY.get(player);
            if (component.getCooldown() > 0) {
                player.sendMessage(Text.translatable("text.redemption.defense_cooldown"), true);
            } else {
                component.useAbility();
                player.getEntityWorld().playSound(
                        null,
                        player.getX(), player.getY(), player.getZ(),
                        RNSounds.EVENT_ENABLE_DEFENSE, SoundCategory.PLAYERS
                );
            }
        }
    }
}
