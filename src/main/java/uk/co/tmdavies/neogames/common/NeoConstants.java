package uk.co.tmdavies.neogames.common;

import com.mojang.logging.LogUtils;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import uk.co.tmdavies.neogames.common.items.NeoRegistrate;

public class NeoConstants {
    public static final String MODID = "neogames";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final NeoRegistrate REGISTRATE = NeoRegistrate.create();
    public static MinecraftServer SERVER = null;
}
