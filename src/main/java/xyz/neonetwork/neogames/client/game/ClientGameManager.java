package xyz.neonetwork.neogames.client.game;

import net.neoforged.neoforge.network.PacketDistributor;
import xyz.neonetwork.neogames.common.game.NeoGame;
import xyz.neonetwork.neogames.common.packets.game.GameData;
import xyz.neonetwork.neogames.common.packets.game.GamePacket;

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

        if (isActive) {
            return;
        }

        GameData gameData = new GameData(game);
        GamePacket gamePacket = new GamePacket(gameData);

        PacketDistributor.sendToServer(gamePacket);
    }
}
