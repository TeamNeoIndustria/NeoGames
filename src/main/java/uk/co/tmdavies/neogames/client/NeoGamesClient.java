package uk.co.tmdavies.neogames.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import uk.co.tmdavies.neogames.client.listeners.ClientListener;
import uk.co.tmdavies.neogames.common.NeoConstants;

@Mod(value = NeoConstants.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = NeoConstants.MODID, value = Dist.CLIENT)
public class NeoGamesClient {
    public NeoGamesClient(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.register(ClientListener.class);
    }
}
