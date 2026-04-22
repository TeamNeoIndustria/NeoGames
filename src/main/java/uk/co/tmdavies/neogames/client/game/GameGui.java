package uk.co.tmdavies.neogames.client.game;

import net.minecraft.network.chat.Component;
import uk.co.tmdavies.neogames.common.NeoConstants;
import uk.co.tmdavies.neogames.common.game.NeoGame;
import uk.co.tmdavies.neogames.common.game.slots.SlotGame;
import xyz.neonetwork.neolib.gui.NeoScreen;
import xyz.neonetwork.neolib.gui.NeoScreenGrid;
import xyz.neonetwork.neolib.textures.NeoTexture;

import java.util.UUID;

public class GameGui {

    public static NeoScreen gameScreen;

    private static void openSlotsGui(SlotGame game) {
        NeoScreenGrid slotGrid = new NeoScreenGrid(20, 20, 2, 13, 13)
                .addStringWidget(4, 2, 5, 5, "Title", Component.literal("Slots"))
                .addButtonWidget(5, 11, 3, 1, "ExitButton", Component.literal("Exit"), null, false, (screen, grid, button) -> {
                    NeoScreen.close();
                });
        gameScreen = new NeoScreen(UUID.randomUUID(), Component.literal("Slots"), NeoTexture.GENERIC, slotGrid, (grid -> {
            ClientGameManager.setGuiActive(false);
            ClientGameManager.invalidateGame();
        }));
        gameScreen.show(false);
    }

    public static void openGui(NeoGame game) {
        switch (game.getName().toLowerCase()) {
            case "slots" -> openSlotsGui((SlotGame) game);
            default -> NeoConstants.LOGGER.error("Invalid Game Instance");
        }
    }
}
