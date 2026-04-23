package xyz.neonetwork.neogames.common.listeners;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import xyz.neonetwork.neogames.common.NeoConstants;
import xyz.neonetwork.neogames.common.commands.MainCommand;

public class ServerListener {
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        NeoConstants.SERVER = event.getServer();
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        MainCommand.register(event.getDispatcher());
    }
}
