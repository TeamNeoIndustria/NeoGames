package uk.co.tmdavies.neogames.common.packets.game;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import uk.co.tmdavies.neogames.common.NeoConstants;

public record GamePacket(GameData gameData) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<GamePacket> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(NeoConstants.MODID, "game"));
    public static final StreamCodec<ByteBuf, GamePacket> STREAM_CODEC = StreamCodec.composite(
            GameData.STREAM_CODEC,
            GamePacket::gameData,
            GamePacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
