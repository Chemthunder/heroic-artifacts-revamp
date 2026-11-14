package net.the_hero_robot.redemption.mixin.compat.collisionpoint;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.bouncingelf10.collisionpoint.whitelist.AfterlightWhitelistClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * @author AcoYT
 */
@Environment(EnvType.CLIENT)
@Mixin(AfterlightWhitelistClient.class)
public abstract class AfterlightWhitelistClientMixin {
    @Shadow
    @Final @Mutable
    public static Set<String> HIDDEN_KEYS;

    @Shadow
    @Final @Mutable
    private static Pattern HIDDEN_ID;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void redemption$addKeys(CallbackInfo ci) {
        HIDDEN_KEYS = new HashSet<>(HIDDEN_KEYS);
        HIDDEN_KEYS.add("item.redemption.corrupted_court_glass");

        HIDDEN_ID = Pattern.compile(HIDDEN_ID.pattern().replace("nexus_spear|", "nexus_spear|corrupted_court_glass"));
    }
}
