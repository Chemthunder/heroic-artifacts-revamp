package net.the_hero_robot.redemption.mixin.compat.collisionpoint;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.item.ItemStack;
import net.the_hero_robot.redemption.impl.index.RNItems;
import org.bouncingelf10.collisionpoint.whitelist.AfterlightWhitelist;
import org.spongepowered.asm.mixin.Mixin;

/**
 * @author AcoYT
 */
@Mixin(AfterlightWhitelist.class)
public abstract class AfterlightWhitelistMixin {
    @WrapMethod(method = "isRestricted")
    private static boolean redemption$hideCorruptedCourtGlass(ItemStack stack, Operation<Boolean> original) {
        return stack.isOf(RNItems.CORRUPTED_COURT_GLASS) || original.call(stack);
    }
}
