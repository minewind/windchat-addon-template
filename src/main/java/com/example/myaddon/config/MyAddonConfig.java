package com.example.myaddon.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.windfire.windchat.config.WindChatConfig.PingSound;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Your addon's settings, saved as config/myaddon.json.
// Add a field here, then a row for it in MySettingsPage.
public class MyAddonConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("myaddon.json");

    public boolean enabled = true;
    public List<String> keywords = new ArrayList<>(List.of("example"));   // lines with these go to the tab
    public boolean highlight = true;                                      // color the keyword in chat too
    public String highlightColor = "#55FFFF";
    public boolean playSound = true;
    public PingSound sound = new PingSound();                             // any game sound, with volume and pitch

    public static MyAddonConfig load() {
        if (Files.exists(PATH)) {
            try (Reader r = Files.newBufferedReader(PATH)) {
                MyAddonConfig cfg = GSON.fromJson(r, MyAddonConfig.class);
                if (cfg != null) {
                    cfg.fixNulls();
                    return cfg;
                }
            } catch (Exception e) {
                System.err.println("[MyAddon] Could not read myaddon.json: " + e.getMessage());
            }
        }
        MyAddonConfig cfg = new MyAddonConfig();
        cfg.save();
        return cfg;
    }

    public void save() {
        try (Writer w = Files.newBufferedWriter(PATH)) {
            GSON.toJson(this, w);
        } catch (Exception e) {
            System.err.println("[MyAddon] Could not save myaddon.json: " + e.getMessage());
        }
    }

    // a hand-edited file can leave things out
    private void fixNulls() {
        if (keywords == null) keywords = new ArrayList<>();
        if (highlightColor == null) highlightColor = "";
        if (sound == null) sound = new PingSound();
    }
}
