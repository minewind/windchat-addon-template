# windchat-addon-template

A starter project for [WindChat](https://github.com/minewind/windchat) addons, for Minecraft 26.3 (Fabric) and WindChat 2.0.

## What you get

- An addon that registers its own chat tab, a page in WindChat's settings menu and a client command
- A feature class that watches chat, copies matching lines to the tab, plays a sound and highlights the keyword
- A JSON config that the settings page edits directly
- A Gradle build for Minecraft 26.3 and Java 25, with the WindChat jar in `libs/`

## Quick start

### 1. Get the template

Click **Use this template** on GitHub, or clone it:

```
git clone https://github.com/minewind/windchat-addon-template my-addon
```

### 2. Rename it

Find and replace across the project:

| Find | Replace with |
| --- | --- |
| `com.example.myaddon` | your package, like `com.yourname.coolfeature` |
| `myaddon` | your mod ID, like `coolfeature` |
| `MyAddon` | your class name, like `CoolFeature` |
| `My Addon`, `My WindChat Addon` | the name players see |

Then move the files in `src/main/java/com/example/myaddon` to match your new package.

### 3. Build and test

```
./gradlew build        # the jar ends up in build/libs
./gradlew runClient    # starts Minecraft with WindChat and your addon loaded
```

You need Java 25. To play with it, put your jar in `mods` next to WindChat and Fabric API.

### Updating WindChat

Replace the jar in `libs/` with the new WindChat jar. Any `windchat-*.jar` there is picked up.

## Project layout

| File | What it does |
| --- | --- |
| `MyAddon.java` | Entry point. Loads the config, adds the tab, settings page, chat listeners and command |
| `features/MyFeature.java` | The addon's work: reads chat and acts on it |
| `gui/MySettingsPage.java` | The page in WindChat's settings menu |
| `config/MyAddonConfig.java` | Settings saved in `config/myaddon.json` |
| `command/MyAddonCommand.java` | `/myaddon`, `/myaddon test` and `/myaddon reload` |

## How WindChat addons work

WindChat finds addons through the `windchat` entrypoint in `fabric.mod.json` and calls `onInitialize()` once at game start, after its own setup:

```json
"entrypoints": {
  "windchat": ["com.example.myaddon.MyAddon"]
}
```

Everything else goes through `com.windfire.windchat.api.WindChat`.

### A tab of your own

```java
AddonTab tab = WindChat.addTab("myaddon", "My Addon", 0x55FFFF);
tab.post("A line in the tab");
tab.alert("A line and a ping");
tab.open();
```

Lines posted to the tab give it an unread badge.

### Reading chat

```java
// every line the game receives, even ones WindChat hides
WindChat.onChat((text, plain) -> { ... });

// each line just before it shows, and you can change it
WindChat.onMessage(message -> {
    message.restyleMatches(pattern, style -> style.withColor(0xFF5555));
    message.markMention();              // also show it in Mentions
    message.playSound(mySound);         // instead of WindChat's ping
    message.hide();                     // or drop it
});
```

`plain` is the line as plain text, with no formatting codes and no timestamp.

### Settings page

```java
WindChat.addSettingsPage("My Addon")
        .section("General")
        .toggle("Enabled", "Turn it on or off.", () -> cfg.enabled, v -> cfg.enabled = v)
        .sound("Sound", "", () -> cfg.sound)
        .color("Color", "", () -> cfg.color, v -> cfg.color = v, 0x55FFFF);
```

Rows: `section`, `foldingSection`, `toggle`, `slider`, `choice`, `text`, `wideText`, `list`, `button`, `info`, `sound` and `color`. Changes apply right away, and `onSettingsSaved()` runs when the menu closes, so that's where you save your config.

The full API reference is in [ADDONS.md](https://github.com/minewind/windchat/blob/main/ADDONS.md). WindChat Notify and Windfire in the WindChat repo are complete addons to learn from.

## License

Apache 2.0. Your own addon can use any license you like.
