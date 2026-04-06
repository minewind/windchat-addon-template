package com.example.myaddon;

import com.example.myaddon.command.MyAddonCommand;
import com.example.myaddon.config.MyAddonConfig;
import com.example.myaddon.features.MyFeature;
import com.example.myaddon.gui.MyAddonConfigCategory;
import com.windfire.windchat.api.AddonTab;
import com.windfire.windchat.api.WindChatAddon;
import com.windfire.windchat.api.WindChatAddonRegistry;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;

import java.util.List;
import java.util.Optional;

/**
 * Main entrypoint for this WindChat addon.
 *
 * <p>Registered as a {@code "windchat"} entrypoint in {@code fabric.mod.json}.
 * WindChat calls {@link #onInitialize()} once after loading its own config 
 * you can safely access {@code WindChatClient.config} at that point.
 *
 * Checklist when copying this template
 * 
 *   Replace every occurrence of {@code myaddon} with your mod ID.
 *   Replace {@code com.example.myaddon} with your package.
 *   Replace {@code MyAddon} with your class name.
 *   Update {@code ADDON_ID}, {@code TAB_ID}, {@code TAB_LABEL}, and
 *       {@code TAB_COLOR} below.
 *   Update {@code fabric.mod.json} with your mod metadata.
 *
 */
public class MyAddon implements WindChatAddon {

    // ── Identity ──────────────────────────────────────────────────────────

    /** Must be unique across all installed addons. Use your mod ID. */
    private static final String ADDON_ID  = "myaddon";

    /**
     * Internal tab ID — passed to
     * {@link com.windfire.windchat.api.WindChatAPI#postToAddonTab}.
     * Must be unique across all addons.
     */
    static final String TAB_ID    = "myaddon_tab";

    /** Short label shown in the WindChat tab bar. Keep it under ~10 chars. */
    static final String TAB_LABEL = "your addon";

    /**
     * ARGB color used for the tab label when it is the active tab.
     * 0xFF_FFD700 = gold. Browse Java Color constants or use an ARGB picker.
     */
    static final int TAB_COLOR = 0xFF_00CCFF; // cyan

    // ── State ─────────────────────────────────────────────────────────────

    private MyAddonConfig          config;
    private MyFeature              feature;
    private MyAddonConfigCategory  configCategory;

    // ── WindChatAddon ─────────────────────────────────────────────────────

    @Override
    public String getAddonId() { return ADDON_ID; }

    @Override
    public void onInitialize() {
        // 1. Load config
        config = MyAddonConfig.load();

        // 2. Initialise features
        feature = new MyFeature(config, WindChatAddonRegistry.getInstance().getAPI(), TAB_ID);

        // 3. Config screen helper
        configCategory = new MyAddonConfigCategory(config, this::reload);

        // 4. Register Fabric events

        // Listen to all incoming chat messages
        ClientReceiveMessageEvents.GAME.register(feature::onChatMessage);

        // 5. Register commands
        ClientCommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess) ->
                        new MyAddonCommand(config, this::reload).register(dispatcher));

        System.out.println("[MyAddon] Loaded.");
    }

    @Override
    public Optional<ConfigCategory> buildConfigCategory(ConfigBuilder builder) {
        return configCategory.build(builder);
    }

    @Override
    public List<AddonTab> getAddonTabs() {
        return List.of(new AddonTab(TAB_ID, TAB_LABEL, TAB_COLOR));
    }

    // ── Reload ────────────────────────────────────────────────────────────

    private void reload() {
        config = MyAddonConfig.load();
        feature.reload(config);
        System.out.println("[MyAddon] Config reloaded.");
    }
}
