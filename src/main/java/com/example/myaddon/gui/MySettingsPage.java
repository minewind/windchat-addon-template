package com.example.myaddon.gui;

import com.example.myaddon.MyAddon;
import com.example.myaddon.config.MyAddonConfig;
import com.windfire.windchat.api.WindChat;

// Your page in WindChat's settings menu (Right Shift, /wconfig or Mod Menu).
// Each row reads and writes MyAddon.config directly. WindChat calls
// MyAddon.onSettingsSaved() when the menu closes, which saves the file.
//
// Rows you can use: section, foldingSection, toggle, slider, choice, text,
// wideText, list, button, info, sound and color. See ADDONS.md in WindChat.
public class MySettingsPage {

    private static MyAddonConfig cfg() {
        return MyAddon.config;
    }

    public static void build() {
        WindChat.addSettingsPage("My Addon")
                .section("General")
                .toggle("Enabled", "Turn the whole addon on or off.",
                        () -> cfg().enabled, v -> cfg().enabled = v)
                .list("Keywords", "Lines with any of these words are copied to the My Addon tab.", "Word",
                        () -> cfg().keywords)

                .section("Highlight")
                .toggle("Highlight keywords", "Color the keyword where it shows in chat.",
                        () -> cfg().highlight, v -> cfg().highlight = v)
                .color("Highlight color", "", () -> cfg().highlightColor, v -> cfg().highlightColor = v, 0x55FFFF)

                .section("Sound")
                .toggle("Play a sound", "", () -> cfg().playSound, v -> cfg().playSound = v)
                .sound("Sound", "Click to pick any game or resource pack sound.", () -> cfg().sound)

                .section("Help")
                .info("Commands", "/myaddon test posts a test line to the tab. /myaddon reload reads myaddon.json again.");
    }
}
