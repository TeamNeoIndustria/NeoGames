package xyz.neonetwork.neogames.common.game;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

public interface NeoGame {
    String getName();
    boolean isActive();

    void setActive(boolean isActive);

    void tickGame();

    @OnlyIn(Dist.CLIENT)
    void syncToServer();

    @OnlyIn(Dist.DEDICATED_SERVER)
    void syncToClient();
}
