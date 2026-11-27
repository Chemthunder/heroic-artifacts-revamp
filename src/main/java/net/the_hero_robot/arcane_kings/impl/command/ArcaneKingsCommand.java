package net.the_hero_robot.arcane_kings.impl.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.the_hero_robot.arcane_kings.impl.cca.entity.GenericKingComponent;
import net.the_hero_robot.arcane_kings.impl.util.KingType;
import net.the_hero_robot.arcane_kings.impl.util.KingTypeArgumentType;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

/**
 * @author AcoYT
 */
public class ArcaneKingsCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment ignoredDedicated) {
        dispatcher.register(literal("arcane_kings")
                .then(literal("set")
                        .then(argument("type", KingTypeArgumentType.kingType()).suggests(KingTypeArgumentType::getSuggestions)
                                .executes(context -> {
                                    ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                                    KingType kingType = KingTypeArgumentType.getKingType(context, "type");

                                    GenericKingComponent.KEY.get(player).setType(kingType);

                                    return Command.SINGLE_SUCCESS;
                                })
                        )
                )
        );
    }
}
