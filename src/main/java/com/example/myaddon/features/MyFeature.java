package com.example.myaddon.features;

import com.example.myaddon.config.MyAddonConfig;
import com.windfire.windchat.api.WindChatAPI;
import net.minecraft.text.Text;

/**
 * Example feature class.
 *
 * This is where your addon's logic lives. Receives chat messages from the
 * Fabric event registered in {@code MyAddon.onInitialize()} and posts
 * interesting ones to the addon's tab via {@link WindChatAPI}.
 *
 * Rename, extend, or replace entirely with whatever your addon needs.
 */
public class MyFeature {

    private MyAddonConfig config;
    private final WindChatAPI api;
    private final String tabId;

    public MyFeature(MyAddonConfig config, WindChatAPI api, String tabId) {
        this.config = config;
        this.api    = api;
        this.tabId  = tabId;
    }

    /**
     * Called for every incoming chat message.
     * Filter, process, and optionally post to the addon tab.
     *
     * @param message The full message Text as received from the server.
     * @param overlay True if this is an action-bar message (usually ignore these).
     */
    public void onChatMessage(Text message, boolean overlay) {
        if (!config.enabled) return;
        if (overlay) return;

        String raw = message.getString();

        // ── Example: echo any message containing "example" to the addon tab ──
        if (raw.toLowerCase().contains("example")) {
            Text formatted = Text.literal("[MyAddon] " + raw)
                    .styled(s -> s.withColor(0xFF_00CCFF)); // cyan
            api.postToAddonTab(tabId, formatted);
            api.playNotificationPing();
        }

        // Add your own detection logic here.
    }

    /** Called when the config is reloaded via /myaddon reload. */
    public void reload(MyAddonConfig newConfig) {
        this.config = newConfig;
    }
}
