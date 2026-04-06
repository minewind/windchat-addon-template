package com.example.myaddon.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.*;
import java.nio.file.Path;

/**
 * JSON-backed config for your addon.
 * Saved to {@code config/myaddon.json}.
 *
 * Add your own fields below and initialise them with sensible defaults.
 * Call {@link #save()} after mutating any field to persist the change.
 */
public class MyAddonConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("myaddon.json");

    // ── Your config fields ────────────────────────────────────────────────

    /** Example boolean setting. */
    public boolean enabled = true;

    /** Example string setting. */
    public String exampleMessage = "Hello from MyAddon!";

    // ── Persistence ───────────────────────────────────────────────────────

    public static MyAddonConfig load() {
        if (CONFIG_PATH.toFile().exists()) {
            try (Reader r = new FileReader(CONFIG_PATH.toFile())) {
                MyAddonConfig cfg = GSON.fromJson(r, MyAddonConfig.class);
                if (cfg != null) return cfg;
            } catch (Exception e) {
                System.err.println("[MyAddon] Failed to load config: " + e.getMessage());
            }
        }
        MyAddonConfig defaults = new MyAddonConfig();
        defaults.save();
        return defaults;
    }

    public void save() {
        try (Writer w = new FileWriter(CONFIG_PATH.toFile())) {
            GSON.toJson(this, w);
        } catch (Exception e) {
            System.err.println("[MyAddon] Failed to save config: " + e.getMessage());
        }
    }
}
