package uk.co.tmdavies.neogames.client.listeners;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import uk.co.tmdavies.neogames.common.packets.game.GamePacket;

public class ClientPayloadHandler {
    @OnlyIn(Dist.CLIENT)
    public static void handleGamePacket(final GamePacket gamePacket, final IPayloadContext context) {

    }
}
