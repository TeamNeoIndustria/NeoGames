package uk.co.tmdavies.neogames.common.files;

import com.google.gson.*;
import org.apache.commons.io.IOUtils;
import uk.co.tmdavies.neogames.common.NeoConstants;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

public class ConfigFile {

    private final String path;
    private final String fileName;
    private File file;

    private JsonObject jsonObj;

    public ConfigFile(String name) {
        if (!name.endsWith(".json")) {
            name = name + ".json";
        }

        this.path = "./config/neogames";
        this.fileName = name;
        this.file = new File(this.path + "/" + this.fileName);

        checkDir();
        checkFile();
    }

    public void checkDir() {
        File dir = new File(this.path);

        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    public void checkFile() {
        if (file.exists()) {
            return;
        }

        try {
            file.createNewFile();
        } catch (IOException exception) {
            NeoConstants.LOGGER.error("Error creating config file.");
            exception.printStackTrace();
        }
    }

    public void loadConfig() {
        this.file = new File(this.path + "/" + this.fileName);

        if (file.length() == 0) {
            switch (this.fileName) {
                case "database.json" -> setDefaultsForDB();
                default -> setDefaults();
            }
        }

        try (FileInputStream inputStream = new FileInputStream(this.path + "/" + this.fileName)) {
            this.jsonObj = JsonParser.parseString(IOUtils.toString(inputStream, Charset.defaultCharset())).getAsJsonObject();
        } catch (IOException e) {
            NeoConstants.LOGGER.error("Error loading config file. Continuing to create new...");
        }
    }

    public void setDefaultsForDB() {
        JsonObject dbObject = new JsonObject();
        dbObject.addProperty("Host", "unset");
        dbObject.addProperty("Port", "unset");
        dbObject.addProperty("DB", "CakeClicker_Data");
        dbObject.addProperty("User", "DB_User");
        dbObject.addProperty("Pass", "DB_Pass");

        pushToFile(dbObject);
    }

    public void setDefaults() {
        JsonObject defaultObject = new JsonObject();

        pushToFile(defaultObject);
    }

    public void pushToFile(JsonObject objectToPush) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter(this.path + "/" + this.fileName)) {
            gson.toJson(objectToPush, writer);
        } catch (IOException exception) {
            NeoConstants.LOGGER.error("Failed to write {} file defaults. \n{}", this.fileName, exception);
        }
    }

    public JsonObject getConfig() {
        if (jsonObj == null) {
            NeoConstants.LOGGER.error("Config was not loaded before getting.");

            return null;
        }

        return jsonObj;
    }

    public JsonObject get(String path) {
        if (jsonObj == null) {
            NeoConstants.LOGGER.error("Config was not loaded before grabbing data.");

            return null;
        }

        return jsonObj.getAsJsonObject(path);
    }

    public JsonElement getElement(String path) {
        if (jsonObj == null) {
            NeoConstants.LOGGER.error("Config was not loaded before grabbing data.");

            return null;
        }

        return jsonObj.get(path);
    }

    public boolean isModEnabled() {
        if (jsonObj == null) {
            NeoConstants.LOGGER.error("Config was not loaded before grabbing data.");

            return true;
        }

        return jsonObj.get("Enabled").getAsBoolean();
    }

    public void verboseConfig() {
        if (jsonObj == null) {
            return;
        }

        JsonObject questsObject = jsonObj.getAsJsonObject("Quests");

        NeoConstants.LOGGER.info("Config Details:");

        for (String key : jsonObj.keySet()) {
            NeoConstants.LOGGER.info("Root: {}", key);
        }

        for (String key : questsObject.keySet()) {
            NeoConstants.LOGGER.info("Quest: {}", key);
        }

        List<JsonObject> sectionObjects = new ArrayList<>();

        for (String key : questsObject.keySet()) {
            JsonObject sectionObject = questsObject.getAsJsonObject(key);

            sectionObjects.add(sectionObject);

            for (String key2 : sectionObject.keySet()) {

                NeoConstants.LOGGER.info("{}: {}: {}", key, key2, sectionObject.get(key2));
            }
        }

        for (JsonObject sectionObject : sectionObjects) {
            for (String key : sectionObject.keySet()) {
                if (key.equals("Weight")) {
                    continue;
                }

                JsonObject questObject = sectionObject.getAsJsonObject(key);

                for (String key2 : questObject.keySet()) {
                    NeoConstants.LOGGER.info("{}: {}: {}", key, key2, questObject.get(key2));
                }
            }
        }

    }

}
