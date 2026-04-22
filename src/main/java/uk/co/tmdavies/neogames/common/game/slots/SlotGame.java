package uk.co.tmdavies.neogames.common.game.slots;

import uk.co.tmdavies.neogames.common.game.NeoGame;

import java.io.Serializable;

public class SlotGame implements NeoGame, Serializable {
    public String name;
    public boolean isActive;

    public SlotGame() {
        this.name = "Slots";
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
