package uk.co.tmdavies.neogames.common.packets.game;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import uk.co.tmdavies.neogames.common.game.NeoGame;

import java.io.*;

public class GameData implements Serializable {
    public NeoGame game;

    public static final StreamCodec<ByteBuf, GameData> STREAM_CODEC =
            ByteBufCodecs.BYTE_ARRAY.map(GameData::fromByteArray, GameData::toByteArray);

    public GameData(NeoGame game) {
        this.game = game;
    }

    public NeoGame getGame() {
        return game;
    }

    public byte[] toByteArray() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos;
        try {
            oos = new ObjectOutputStream(baos);
            oos.writeObject(this);
            oos.flush();
        } catch (IOException e) {
            e.printStackTrace();
            return new byte[0];
        }
        return baos.toByteArray();
    }

    public static GameData fromByteArray(byte[] bytes) {
        ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
        ObjectInputStream ois;
        try {
            ois = new ObjectInputStream(bais);
            return (GameData) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
