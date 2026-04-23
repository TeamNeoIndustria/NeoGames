package xyz.neonetwork.neogames.common.listeners;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import xyz.neonetwork.neogames.common.NeoConstants;
import xyz.neonetwork.neogames.common.packets.game.GamePacket;

public class ServerPayloadHandler {
    @OnlyIn(Dist.DEDICATED_SERVER)
    public static void handleGamePacketEvent(final GamePacket gamePacket, final IPayloadContext context) {
        NeoConstants.LOGGER.info("{} instance sent back to server by {}.", gamePacket.gameData().getGame().getName(), context.player().getStringUUID());
    }
}
