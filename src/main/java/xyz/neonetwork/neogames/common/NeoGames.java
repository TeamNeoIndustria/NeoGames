package xyz.neonetwork.neogames.common;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import xyz.neonetwork.neogames.common.files.ConfigManager;
import xyz.neonetwork.neogames.common.items.GameItems;
import xyz.neonetwork.neogames.common.listeners.ServerListener;

@Mod(NeoConstants.MODID)
public class NeoGames {
    public NeoGames(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        NeoConstants.REGISTRATE.registerEventListeners(modEventBus);
        NeoForge.EVENT_BUS.register(new ServerListener());
        GameItems.register();
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Config
        ConfigManager.initConfigs();
        ConfigManager.loadConfigs();
    }
}
