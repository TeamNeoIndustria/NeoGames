package xyz.neonetwork.neogames.client.listeners;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import xyz.neonetwork.neogames.common.packets.game.GamePacket;

public class ClientPayloads {
    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.executesOn(HandlerThread.NETWORK);
        registrar.playBidirectional(
                GamePacket.TYPE,
                GamePacket.STREAM_CODEC,
                ClientPayloadHandler::handleGamePacketEvent
        );
    }
}
