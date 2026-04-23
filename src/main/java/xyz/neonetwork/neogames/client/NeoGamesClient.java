package xyz.neonetwork.neogames.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import xyz.neonetwork.neogames.client.listeners.ClientPayloads;
import xyz.neonetwork.neogames.common.NeoConstants;

@Mod(value = NeoConstants.MODID, dist = Dist.CLIENT)
public class NeoGamesClient {
    public NeoGamesClient(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.register(ClientPayloads.class);
        //NeoForge.EVENT_BUS.register(new ClientListener());
    }
}
