package com.example.myaddon.gui;

import com.example.myaddon.config.MyAddonConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.text.Text;

import java.util.Optional;

/**
 * Builds the ClothConfig category for your addon and injects it into
 * WindChat's settings screen.
 *
 * Add entries for each of your {@link MyAddonConfig} fields.
 * The save consumer on each entry is called when the user clicks "Save"
 * in the WindChat settings screen; call {@code config.save()} at the end
 * of each consumer if you want the change persisted immediately.
 */
public class MyAddonConfigCategory {

    private final MyAddonConfig config;
    private final Runnable      reloadCallback;

    public MyAddonConfigCategory(MyAddonConfig config, Runnable reloadCallback) {
        this.config         = config;
        this.reloadCallback = reloadCallback;
    }

    public Optional<ConfigCategory> build(ConfigBuilder builder) {
        ConfigCategory cat = builder.getOrCreateCategory(Text.literal("your addon"));
        ConfigEntryBuilder eb = builder.entryBuilder();

        // ── Example: boolean toggle ───────────────────────────────────────
        cat.addEntry(eb.startBooleanToggle(Text.literal("Enabled"), config.enabled)
                .setDefaultValue(true)
                .setTooltip(Text.literal("Enable or disable your addon entirely."))
                .setSaveConsumer(v -> {
                    config.enabled = v;
                    config.save();
                })
                .build());

        // ── Example: string field ─────────────────────────────────────────
        cat.addEntry(eb.startStrField(
                Text.literal("Example Message"), config.exampleMessage)
                .setDefaultValue("Hello from MyAddon!")
                .setTooltip(Text.literal("A sample string setting."))
                .setSaveConsumer(v -> {
                    config.exampleMessage = v.strip();
                    config.save();
                })
                .build());

        // Add more entries here as you add fields to MyAddonConfig.

        return Optional.of(cat);
    }
}
