package xyz.neonetwork.neogames.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import xyz.neonetwork.neogames.common.NeoConstants;
import xyz.neonetwork.neogames.common.game.NeoGame;
import xyz.neonetwork.neogames.common.game.pennypusher.PennyPusherGame;
import xyz.neonetwork.neogames.common.game.slots.SlotGame;
import xyz.neonetwork.neogames.common.packets.game.GameData;
import xyz.neonetwork.neogames.common.packets.game.GamePacket;

public class MainCommand {
    public static String commandName = "neogames";

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal(commandName)
                        .then(
                                Commands.literal("open")
                                        .requires(source -> source.hasPermission(2))
                                        .then(Commands.argument("type", StringArgumentType.string())
                                                .executes(MainCommand::openOption))
                        )
        );
    }

    public static Object[] extractContext(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Object[] extraction = new Object[] {
                context.getSource(),
                context.getSource().getPlayer()
        };

        if (extraction[1] == null) {
            NeoConstants.LOGGER.error("MainCommand sender is null");

            return null;
        }

        return extraction;
    }

    public static int openOption(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Object[] extract = extractContext(context);

        if (extract == null) {
            return 0;
        }

        ServerPlayer player = (ServerPlayer) extract[1];
        String type = StringArgumentType.getString(context, "type");

        NeoGame game;

        switch (type.toLowerCase()) {
            case "slots" -> game = new SlotGame();
            case "pennypusher" -> game = new PennyPusherGame();
            default -> {
                player.sendSystemMessage(Component.literal("Invalid Game Type.").withStyle(ChatFormatting.RED));

                return 0;
            }
        }

        GameData gameData = new GameData(game);
        GamePacket gamePacket = new GamePacket(gameData);

        PacketDistributor.sendToPlayer(player, gamePacket);

        return 1;
    }
}
