package com.example.myaddon;

import com.example.myaddon.command.MyAddonCommand;
import com.example.myaddon.config.MyAddonConfig;
import com.example.myaddon.features.MyFeature;
import com.example.myaddon.gui.MySettingsPage;
import com.windfire.windchat.api.AddonTab;
import com.windfire.windchat.api.WindChat;
import com.windfire.windchat.api.WindChatAddon;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

// The addon's entry point. It's listed under "windchat" in fabric.mod.json,
// and WindChat calls onInitialize() once at game start, after its own setup.
public class MyAddon implements WindChatAddon {

    public static MyAddonConfig config;
    public static AddonTab tab;

    @Override
    public void onInitialize() {
        config = MyAddonConfig.load();

        // a tab after WindChat's own tabs; the color is for its label (0 = theme color)
        tab = WindChat.addTab("myaddon", "My Addon", 0x55FFFF);

        // a page in the WindChat settings menu
        MySettingsPage.build();

        // chat, before and after WindChat sorts it (see MyFeature)
        MyFeature feature = new MyFeature();
        WindChat.onChat(feature::onChat);
        WindChat.onMessage(feature::onMessage);

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                MyAddonCommand.register(dispatcher));
    }

    // The settings menu was closed: save what changed.
    @Override
    public void onSettingsSaved() {
        config.save();
    }

    public static void reload() {
        config = MyAddonConfig.load();
    }
}
