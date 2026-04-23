package xyz.neonetwork.neogames.client.listeners;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import xyz.neonetwork.neogames.client.game.ClientGameManager;
import xyz.neonetwork.neogames.client.game.GameGui;
import xyz.neonetwork.neogames.common.packets.game.GamePacket;

public class ClientPayloadHandler {
    @OnlyIn(Dist.CLIENT)
    public static void handleGamePacket(final GamePacket gamePacket, final IPayloadContext context) {
        ClientGameManager.setGame(gamePacket.gameData().getGame());
        GameGui.openGui(gamePacket.gameData().getGame());
    }
}
