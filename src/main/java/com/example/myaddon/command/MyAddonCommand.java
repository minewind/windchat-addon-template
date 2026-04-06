package com.example.myaddon.command;

import com.example.myaddon.config.MyAddonConfig;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;

/**
 * Registers client commands for your addon.
 *
 * Current commands:
 *   /myaddon reload    — reload config from disk
 *   /myaddon help      — print available commands
 *
 * Add your own sub-commands using additional {@code .then(...)} chains.
 */
public class MyAddonCommand {

    private final MyAddonConfig config;
    private final Runnable      reloadFn;

    public MyAddonCommand(MyAddonConfig config, Runnable reloadFn) {
        this.config   = config;
        this.reloadFn = reloadFn;
    }

    public void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(
            ClientCommandManager.literal("myaddon")

                .then(ClientCommandManager.literal("reload")
                    .executes(ctx -> {
                        reloadFn.run();
                        msg(ctx.getSource(), "§a[MyAddon] Config reloaded.");
                        return 1;
                    }))

                .then(ClientCommandManager.literal("help")
                    .executes(ctx -> {
                        msg(ctx.getSource(), "§6[MyAddon] Commands:");
                        msg(ctx.getSource(), "  §e/myaddon reload §7— reload config");
                        msg(ctx.getSource(), "  §e/myaddon help   §7— show this help");
                        return 1;
                    }))
        );
    }

    private static void msg(FabricClientCommandSource src, String text) {
        src.sendFeedback(Text.literal(text));
    }
}
