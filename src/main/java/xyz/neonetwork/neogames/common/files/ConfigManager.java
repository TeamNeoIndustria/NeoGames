package xyz.neonetwork.neogames.common.files;

import xyz.neonetwork.neogames.common.NeoConstants;

import java.util.HashMap;

public class ConfigManager {

    public static HashMap<String, ConfigFile> configFiles = new HashMap<>();

    public static void initConfigs() {
        // Player Data
        addConfig("playerdata");
    }

    public static void loadConfigs() {
        configFiles.forEach((name, config) -> config.loadConfig());
    }

    public static void addConfig(String name) {
        configFiles.put(name, new ConfigFile(name.endsWith(".json") ? name.concat(".json") : name));
    }

    public static void removeConfig(String name) {
        if (!configFiles.containsKey(name)) {
            NeoConstants.LOGGER.error("Attempted to remove config that does not exist. [{}]", name);
            return;
        }

        configFiles.remove(name);
    }

}
