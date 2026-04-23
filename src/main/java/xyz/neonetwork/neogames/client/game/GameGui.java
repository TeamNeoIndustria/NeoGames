package xyz.neonetwork.neogames.client.game;

import net.minecraft.network.chat.Component;
import xyz.neonetwork.neogames.common.NeoConstants;
import xyz.neonetwork.neogames.common.game.NeoGame;
import xyz.neonetwork.neogames.common.game.pennypusher.PennyPusherGame;
import xyz.neonetwork.neogames.common.game.slots.SlotGame;
import xyz.neonetwork.neolib.gui.NeoScreen;
import xyz.neonetwork.neolib.gui.NeoScreenGrid;
import xyz.neonetwork.neolib.textures.NeoTexture;

import java.util.UUID;

public class GameGui {

    public static NeoScreen gameScreen;

    public static void openSlotsGui(SlotGame game) {
        ClientGameManager.setGuiActive(true);

        NeoScreenGrid slotGrid = new NeoScreenGrid(20, 20, 2, 13, 13)
                .addStringWidget(4, 2, 5, 5, "Title", Component.literal("Slots"))
                .addButtonWidget(5, 11, 3, 1, "ExitButton", Component.literal("Exit"), null, false, (screen, grid, button) -> {
                    NeoScreen.close();
                });
        gameScreen = new NeoScreen(UUID.randomUUID(), Component.literal(game.getName()), NeoTexture.GENERIC, slotGrid, (grid -> {
            ClientGameManager.setGuiActive(false);
            ClientGameManager.invalidateGame();
        }));

        gameScreen.show(false);
    }

    public static void openPennyGui(PennyPusherGame game) {
        ClientGameManager.setGuiActive(true);

        NeoScreenGrid slotGrid = new NeoScreenGrid(20, 20, 2, 13, 13)
                .addStringWidget(4, 2, 5, 1, "Title", Component.literal("Penny Pusher"))
                .addButtonWidget(5, 11, 3, 1, "ExitButton", Component.literal("Exit"), null, false, (screen, grid, button) -> {
                    NeoScreen.close();
                });
        gameScreen = new NeoScreen(UUID.randomUUID(), Component.literal(game.getName()), NeoTexture.GENERIC, slotGrid, (grid -> {
            ClientGameManager.setGuiActive(false);
            ClientGameManager.invalidateGame();
        }));

        gameScreen.show(false);
    }

    public static void openGui(NeoGame game) {
        switch (game.getName().toLowerCase()) {
            case "slots" -> openSlotsGui((SlotGame) game);
            case "pennypusher" -> openPennyGui((PennyPusherGame) game);
            default -> NeoConstants.LOGGER.error("Invalid Game Instance");
        }
    }
}
