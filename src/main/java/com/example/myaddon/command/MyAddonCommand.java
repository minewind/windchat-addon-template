package com.example.myaddon.command;

import com.example.myaddon.MyAddon;
import com.mojang.brigadier.CommandDispatcher;
import com.windfire.windchat.api.WindChat;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

// Client commands for the addon:
//   /myaddon reload   read config/myaddon.json again
//   /myaddon test     post a test line to the addon's tab
// Add your own with more .then(...) blocks.
public class MyAddonCommand {

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommands.literal("myaddon")
                .executes(ctx -> {
                    WindChat.notice("[MyAddon] Commands: /myaddon reload, /myaddon test");
                    return 1;
                })
                .then(ClientCommands.literal("reload").executes(ctx -> {
                    MyAddon.reload();
                    WindChat.notice("[MyAddon] Config reloaded.");
                    return 1;
                }))
                .then(ClientCommands.literal("test").executes(ctx -> {
                    MyAddon.tab.alert("This is a test line from My Addon.");
                    MyAddon.tab.open();
                    return 1;
                })));
    }
}
