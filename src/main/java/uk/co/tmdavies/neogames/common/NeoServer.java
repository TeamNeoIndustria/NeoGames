package uk.co.tmdavies.neogames.common;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import uk.co.tmdavies.neogames.common.listeners.ServerListener;
import uk.co.tmdavies.neogames.common.listeners.ServerPayloads;

@Mod(value = NeoConstants.MODID, dist = Dist.DEDICATED_SERVER)
@EventBusSubscriber(modid = NeoConstants.MODID, value = Dist.DEDICATED_SERVER)
public class NeoServer {
    public NeoServer(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.register(ServerPayloads.class);
        NeoForge.EVENT_BUS.register(ServerListener.class);
    }
}
