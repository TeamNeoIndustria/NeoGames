package xyz.neonetwork.neogames.common;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import xyz.neonetwork.neogames.common.listeners.ServerPayloads;

@Mod(value = NeoConstants.MODID, dist = Dist.DEDICATED_SERVER)
public class NeoServer {
    public NeoServer(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.register(ServerPayloads.class);
    }
}
