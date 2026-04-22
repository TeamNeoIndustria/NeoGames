package uk.co.tmdavies.neogames.common.listeners;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import uk.co.tmdavies.neogames.common.packets.game.GamePacket;

public class ServerPayloadHandler {
    @OnlyIn(Dist.DEDICATED_SERVER)
    public static void handleGamePacketEvent(final GamePacket gamePacket, final IPayloadContext context) {

    }
}
