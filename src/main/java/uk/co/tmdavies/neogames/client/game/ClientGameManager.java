package uk.co.tmdavies.neogames.client.game;

import net.neoforged.neoforge.network.PacketDistributor;
import uk.co.tmdavies.neogames.common.game.NeoGame;
import uk.co.tmdavies.neogames.common.packets.game.GameData;
import uk.co.tmdavies.neogames.common.packets.game.GamePacket;

public class ClientGameManager {
    private static NeoGame game;

    public static NeoGame getGame() {
        return game;
    }

    public static void setGame(NeoGame newGame) {
        game = newGame;
    }

    public static boolean isValidGame() {
        return game != null;
    }

    public static void invalidateGame() {
        game = null;
    }

    public static void setGuiActive(boolean isActive) {
        game.setActive(isActive);

        GameData gameData = new GameData(game);
        GamePacket gamePacket = new GamePacket(gameData);

        PacketDistributor.sendToServer(gamePacket);
    }
}
