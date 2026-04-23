package xyz.neonetwork.neogames.common.game.slots;

import net.neoforged.neoforge.network.PacketDistributor;
import xyz.neonetwork.neogames.common.NeoConstants;
import xyz.neonetwork.neogames.common.game.NeoGame;
import xyz.neonetwork.neogames.common.packets.game.GameData;
import xyz.neonetwork.neogames.common.packets.game.GamePacket;

import java.io.Serializable;

public class SlotGame implements NeoGame, Serializable {
    public String name;
    public boolean isActive;

    public SlotGame() {
        this.name = "slots";
        this.isActive = false;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public boolean isActive() {
        return this.isActive;
    }

    @Override
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public void tickGame() {
        NeoConstants.LOGGER.info("slots game tick");
    }

    @Override
    public void syncToServer() {
        NeoConstants.LOGGER.info("slots sync to server");

        GameData gameData = new GameData(this);
        GamePacket gamePacket = new GamePacket(gameData);

        PacketDistributor.sendToServer(gamePacket);
    }

    @Override
    public void syncToClient() {
        NeoConstants.LOGGER.info("slots sync to client");
    }
}
