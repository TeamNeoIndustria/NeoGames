package uk.co.tmdavies.neogames.common;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import uk.co.tmdavies.neogames.common.files.ConfigManager;
import uk.co.tmdavies.neogames.common.items.GameItems;

@Mod(NeoConstants.MODID)
public class NeoGames {
    public NeoGames(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        NeoConstants.REGISTRATE.registerEventListeners(modEventBus);
        GameItems.register();
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Config
        ConfigManager.initConfigs();
        ConfigManager.loadConfigs();
    }
}
