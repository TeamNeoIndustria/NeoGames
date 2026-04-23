package xyz.neonetwork.neogames.common.game.pennypusher;

import xyz.neonetwork.neogames.common.game.NeoGame;

import java.io.Serializable;

public class PennyPusherGame implements NeoGame, Serializable {
    public String name;
    public boolean isActive;

    public PennyPusherGame() {
        this.name = "pennypusher";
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

    }

    @Override
    public void syncToServer() {

    }

    @Override
    public void syncToClient() {

    }
}
