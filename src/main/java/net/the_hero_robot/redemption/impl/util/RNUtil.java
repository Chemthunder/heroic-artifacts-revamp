package net.the_hero_robot.redemption.impl.util;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Ownable;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.the_hero_robot.redemption.impl.cca.entity.CorruptedComponent;
import net.the_hero_robot.redemption.impl.cca.entity.JudgementComponent;
import net.the_hero_robot.redemption.impl.component.KatanaComponent;
import net.the_hero_robot.redemption.impl.index.RNItems;
import net.the_hero_robot.redemption.impl.item.KatanaItem;
import org.joml.Vector4i;

import java.util.List;

/**
 * @author AcoYT
 */
public class RNUtil {
    public static final Codec<Vector4i> VECTOR_4I_CODEC = Codec.INT.listOf()
            .comapFlatMap(list ->
                    Util.decodeFixedLengthList(list, 4).map(listX -> new Vector4i(
                            listX.getFirst(), listX.get(1), listX.get(2), listX.get(3))
                    ), vec4i -> List.of(vec4i.x(), vec4i.y(), vec4i.z(), vec4i.w())
            );

    public static final PacketCodec<ByteBuf, Vector4i> VECTOR_4I_PACKET_CODEC = PacketCodecs.codec(VECTOR_4I_CODEC);

    public static <T> ItemStack copy(ItemStack stack, ComponentType<T> type, T value) {
        ItemStack itemStack = stack.copy();
        itemStack.set(type, value);
        if (value instanceof KatanaComponent component) {
            itemStack.set(DataComponentTypes.ATTRIBUTE_MODIFIERS, KatanaItem.createAttributeModifiers(component.bladeType()));
        }

        return itemStack;
    }

    public static void cooldownAllSheath(PlayerEntity player, int cd) {
        player.getItemCooldownManager().set(RNItems.AMETHYST_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.ASHIRO_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.COPPER_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.EMERALD_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.LAPIS_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.NETHERITE_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.QUARTZ_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.REDSTONE_KATANA, cd);
        player.getItemCooldownManager().set(RNItems.SCULK_KATANA, cd);
    }

    public static Identifier formatKatanaId(ItemStack stack, boolean itemPrefix) {
        KatanaComponent component = KatanaComponent.get(stack);
        return formatKatanaId(stack.getItem(), component.bladeType(), component.type(), itemPrefix);
    }

    public static Identifier formatKatanaId(Item item, KatanaComponent.BladeType bladeType, KatanaType katanaType, boolean itemPrefix) {
        Identifier itemId = Registries.ITEM.getId(item);

        if (bladeType == KatanaComponent.BladeType.KATANA) {
            return itemId.withPath(katanaType.id + "_katana").withPrefixedPath(itemPrefix ? "item/" : "");
        } else if (bladeType == KatanaComponent.BladeType.SHEATH) {
            return itemId.withPath(katanaType.id + "_sheath").withPrefixedPath(itemPrefix ? "item/" : "");
        } else {
            return itemId.withPath("sheathed_" + katanaType.id + "_katana").withPrefixedPath(itemPrefix ? "item/" : "");
        }
    }

    public static boolean isGeneralJudge(Entity entity) {
        return JudgementComponent.isJudgement(entity) || CorruptedComponent.isCrowned(entity);
    }

    public static boolean isValidEntityForKill(LivingEntity living) {
        boolean isOwned = (living instanceof Ownable ownable && ownable.getOwner() != null) || living instanceof HorseEntity;
        return living.isAlive() && !living.isRemoved() && !living.isSpectator() && !(living instanceof PlayerEntity) && !isOwned && !living.getType().isIn(TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of("putrid", "unkillable")));
    }
}
