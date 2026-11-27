package net.the_hero_robot.redemption.data.provider.client;


import net.acoyt.acornlib.api.template.OrganizedLanguageProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.registry.RegistryWrapper;
import net.the_hero_robot.arcane_kings.impl.index.AKItems;
import net.the_hero_robot.redemption.impl.index.RNItems;
import net.the_hero_robot.redemption.impl.index.data.RNDamageTypes;
import net.the_hero_robot.redemption.impl.index.tag.RNItemTags;

import java.util.concurrent.CompletableFuture;

import static net.acoyt.acornlib.api.util.DataUtils.registerDamageType;

/**
 * @author AcoYT
 */
public class RNLanguageProvider extends OrganizedLanguageProvider {
    public RNLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    public void generateDamageTypes(RegistryWrapper.WrapperLookup provider, TranslationBuilder builder) {
        registerDamageType(builder, RNDamageTypes.KATANA,
                "%1$s was cut in half",
                "%1$s was cut in half by %2$s wielding %3$s",
                "%1$s was cut in half by %2$s"
        );

        registerDamageType(builder, RNDamageTypes.DESCEND,
                "%1$s's purpose was revoked",
                "%1$s's purpose was revoked by %2$s with %3$s",
                "%1$s's purpose was revoked by %2$s"
        );

        registerDamageType(builder, RNDamageTypes.IMMOLATION,
                "%1$s was immolated",
                "%1$s was immolated by %2$s",
                "%1$s was immolated by %2$s"
        );
    }

    public void generateItemGroups(RegistryWrapper.WrapperLookup provider, TranslationBuilder builder) {
        builder.add("itemGroup.redemption", "Redemption");
        builder.add("itemGroup.arcane_kings", "Arcane Kings");
    }

    public void generateRegistrants(RegistryWrapper.WrapperLookup registries, TranslationBuilder builder) {
        RNItems.ITEMS.registerLang(registries, builder);
        AKItems.ITEMS.registerLang(registries, builder);
    }

    public void generateTags(RegistryWrapper.WrapperLookup registries, TranslationBuilder builder) {
        RNItemTags.BUILDER.registerLang(registries, builder);
    }

    public void generateTexts(RegistryWrapper.WrapperLookup registries, TranslationBuilder builder) {
        builder.add("tooltip.redemption.court_glass.0", "An ancient artifact that has been passed down");
        builder.add("tooltip.redemption.court_glass.1", "time and time again from one Judge to the next.");
        builder.add("tooltip.redemption.court_glass.2", "It's your turn now.");

        builder.add("tooltip.redemption.corrupted_court_glass.0", "An ancient artifact that has been passed down");
        builder.add("tooltip.redemption.corrupted_court_glass.1", "time and time again from one Judge to the next.");
        builder.add("tooltip.redemption.corrupted_court_glass.2", "You stole it from me. This act will be repaid in blood.");

        builder.add("tooltip.redemption.hunters_glass.0", "An artifact from a time long ago.");
        builder.add("tooltip.redemption.hunters_glass.1", "It was said to be once wielded by the Last Judge.");
        builder.add("tooltip.redemption.hunters_glass.2", "Now, it's in your hands. Don't let her down.");

        builder.add("key.categories.redemption", "Redemption");
        builder.add("key.redemption.use_immolation", "Use Immolation");
        builder.add("key.redemption.switch_gamemode", "Switch Game Mode");
        builder.add("key.redemption.use_defense", "Use Defense");

        builder.add("key.categories.arcane_kings", "Arcane Kings");
        builder.add("key.arcane_kings.petrify_target", "Petrify Target");

        builder.add("lore.courtling", "Courtling");

        builder.add("text.redemption.judgement_crowned", "%s was crowned for Judgement");
        builder.add("text.redemption.judgement_forced", "%s forced themself into Judgement");

        builder.add("text.redemption.defense_cooldown", "Defense is still on cooldown");
        builder.add("text.redemption.cooldown_end", "Defense is no longer on cooldown");
    }
}
