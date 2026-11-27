package net.the_hero_robot.arcane_kings.impl.util;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.argument.EnumArgumentType;
import net.minecraft.server.command.ServerCommandSource;

import java.util.concurrent.CompletableFuture;

/**
 * @author AcoYT
 */
public class KingTypeArgumentType extends EnumArgumentType<KingType> {
    public KingTypeArgumentType() {
        super(KingType.CODEC, KingType::values);
    }

    public static EnumArgumentType<KingType> kingType() {
        return new KingTypeArgumentType();
    }

    public static KingType getKingType(CommandContext<ServerCommandSource> context, String id) {
        return context.getArgument(id, KingType.class);
    }

    public static CompletableFuture<Suggestions> getSuggestions(CommandContext<ServerCommandSource> context, SuggestionsBuilder builder) {
        for (KingType type : KingType.values()) {
            builder.suggest(type.asString());
        }

        return builder.buildFuture();
    }
}
