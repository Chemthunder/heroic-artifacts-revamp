package net.the_hero_robot.redemption.impl.item;

import com.nitron.nitrogen.util.interfaces.ColorableItem;
import com.nitron.nitrogen.util.interfaces.ScreenShaker;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.the_hero_robot.redemption.impl.cca.entity.CorruptedComponent;
import net.the_hero_robot.redemption.impl.cca.entity.flash.JudgementFlashComponent;
import net.the_hero_robot.redemption.impl.index.RNSounds;

import java.util.List;

/**
 * @author AcoYT
 * @author Chemthunder
 */
public class CorruptedCourtGlassItem extends Item implements ColorableItem {
    public CorruptedCourtGlassItem(Settings settings) {
        super(settings);
    }

    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.isSneaking() && isApollo(user)) {
            if (hand == Hand.OFF_HAND && !CorruptedComponent.isCrowned(user)) {
                becomeJudgement(user, world, user.getOffHandStack());

                user.getItemCooldownManager().set(stack.getItem(), 180);
                return TypedActionResult.success(user.getStackInHand(hand));
            }
        }

        return super.use(world, user, hand);
    }

    public void becomeJudgement(PlayerEntity player, World world, ItemStack offStack) {
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();

        CorruptedComponent component = CorruptedComponent.KEY.get(player);

        component.setCrowned(true);
        player.setHealth(player.getMaxHealth());

        for (PlayerEntity playerEntity : world.getPlayers()) {
            JudgementFlashComponent.KEY.get(playerEntity).setFlashTicks(20);

            playerEntity.playSound(SoundEvents.BLOCK_CONDUIT_AMBIENT_SHORT);
            playerEntity.playSound(SoundEvents.ENTITY_WARDEN_HEARTBEAT);
            playerEntity.playSound(SoundEvents.ENTITY_WARDEN_EMERGE);
            playerEntity.playSound(RNSounds.EVENT_BECOME_JUDGE);
        }

        if (!player.isInCreativeMode()) offStack.decrement(1);

        if (world instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ParticleTypes.SOUL, x, y + 0.6f, z, 50, 0.3f, 0.5f, 0.3f, 0.3f);
            serverWorld.spawnParticles(ParticleTypes.SCULK_SOUL, x, y + 0.6f, z, 50, 0.3f, 0.5f, 0.3f, 0.3f);
            serverWorld.spawnParticles(ParticleTypes.GLOW, x, y + 0.6f, z, 50, 0.3f, 0.5f, 0.3f, 0.3f);
            if (player instanceof ScreenShaker screenShaker) {
                screenShaker.addScreenShake(5, 1);
            }

            serverWorld.getServer().getPlayerManager().broadcast(Text.translatable("text.redemption.judgement_forced", player.getDisplayName()), false);
        }
    }

    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        for (int i = 0; i < 3; i++) {
            tooltip.add(Text.translatable("tooltip.redemption.corrupted_court_glass." + i).withColor(0xFF6daade));
        }

        super.appendTooltip(stack, context, tooltip, type);
    }

    public int startColor(ItemStack stack) {
        return 0xFF6daade;
    }

    public int endColor(ItemStack stack) {
        return 0xFF31506c;
    }

    public int backgroundColor(ItemStack stack) {
        return 0xF0112638;
    }

    public static boolean isApollo(Entity entity) {
        if (entity == null) return false;
        return FabricLoader.getInstance().isDevelopmentEnvironment() || entity.getUuidAsString().equals("bc4f33a6-2e69-4b61-8c6d-aa23ce5d9892");
    }
}
