package uk.co.tmdavies.neogames.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import uk.co.tmdavies.neogames.common.NeoConstants;
import uk.co.tmdavies.neogames.common.game.slots.SlotGame;
import uk.co.tmdavies.neogames.common.packets.game.GameData;
import uk.co.tmdavies.neogames.common.packets.game.GamePacket;

public class MainCommand {
    public static String commandName = "neogames";

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal(commandName)
                        .then(
                                Commands.literal("slots")
                                        .requires(source -> source.hasPermission(2))
                                        .executes(MainCommand::slotsOption)
                        )
        );
    }

    public static Object[] extractContext(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Object[] extraction = new Object[]{
                context.getSource(),
                context.getSource().getPlayer()
        };

        if (extraction[1] == null) {
            NeoConstants.LOGGER.error("MainCommand sender is null");

            return null;
        }

        return extraction;
    }

    public static int slotsOption(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if (!context.getSource().getServer().isDedicatedServer()) {
            return 0;
        }

        Object[] extract = extractContext(context);

        if (extract == null) {
            return 0;
        }

        ServerPlayer player = (ServerPlayer) extract[1];
        SlotGame slotGame = new SlotGame();
        GameData gameData = new GameData(slotGame);
        GamePacket gamePacket = new GamePacket(gameData);

        PacketDistributor.sendToPlayer(player, gamePacket);

        return 1;
    }
}
