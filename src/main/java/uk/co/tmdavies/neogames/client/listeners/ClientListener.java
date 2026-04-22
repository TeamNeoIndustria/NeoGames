package uk.co.tmdavies.neogames.client.listeners;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import uk.co.tmdavies.neogames.common.NeoConstants;

public class ClientListener {
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        NeoConstants.SERVER = event.getServer();
    }
}
