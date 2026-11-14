package net.the_hero_robot.redemption.impl.util;

import net.acoyt.acornlib.api.template.CompatMixinPlugin;
import net.fabricmc.loader.api.FabricLoader;

/**
 * @author AcoYT
 */
public class RNMixinPlugin extends CompatMixinPlugin {
    public RNMixinPlugin() {
        super("net.the_hero_robot.redemption.mixin.");
    }

    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String compat = formatCompat(mixinClassName);
        if (compat.equals("collisionpoint")) {
            return FabricLoader.getInstance().isModLoaded("collision-point");
        }

        return super.shouldApplyMixin(targetClassName, mixinClassName);
    }
}
