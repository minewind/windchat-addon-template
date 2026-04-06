# windchat-addon-template

A batteries-included starter template for building WindChat addons.

## What you get

- A working `WindChatAddon` implementation with a registered tab, a ClothConfig settings category, and a client command.
- A placeholder feature class showing how to listen to chat events and post to your tab.
- A JSON-backed config class.
- Full Gradle build setup targeting Fabric 1.21.1.

## Quick start

### 1. Clone and rename

```bash
git clone https://github.com/your-org/windchat-addon-template.git my-addon
cd my-addon
```

Do a project-wide find-and-replace:

| Find | Replace with |
|------|-------------|
| `com.example.myaddon` | your package, e.g. `com.yourname.myaddon` |
| `myaddon` | your mod ID, e.g. `coolfeatures` |
| `MyAddon` | your addon class name, e.g. `CoolFeaturesAddon` |
| `your addon` | display name shown in the tab bar / settings |

### 2. Point at WindChat

In `gradle.properties`, set `windchat_jar_dir` to the directory containing the WindChat jar, **or** copy the WindChat jar into `libs/` and update `build.gradle` accordingly.

```properties
windchat_jar_dir=../windchat/build/libs
```

### 3. Build

```bash
./gradlew build
```

Drop the output jar from `build/libs/` into your Minecraft `mods/` folder alongside `windchat-*.jar`.

---

## How WindChat addons work

WindChat scans the `"windchat"` Fabric entrypoint at startup and calls `onInitialize()` on every registered `WindChatAddon`. Your addon:

1. **Registers itself** in `fabric.mod.json` under the `"windchat"` entrypoint key.
2. **Implements** `WindChatAddon` — specifically `onInitialize()`, `getAddonId()`, and optionally `buildConfigCategory()` and `getAddonTabs()`.
3. **Uses `WindChatAPI`** (via `WindChatAddonRegistry.getInstance().getAPI()`) at runtime to post messages and play sounds.

### Posting to your tab

```java
WindChatAPI api = WindChatAddonRegistry.getInstance().getAPI();
api.postToAddonTab("myaddon_tab", Text.literal("Hello from your addon!"));
```

### Playing the notification ping

```java
api.playNotificationPing();
```

### Adding a ClothConfig category

Return your category from `buildConfigCategory(ConfigBuilder builder)`:

```java
@Override
public Optional<ConfigCategory> buildConfigCategory(ConfigBuilder builder) {
    ConfigCategory cat = builder.getOrCreateCategory(Text.literal("your addon"));
    // ... add entries ...
    return Optional.of(cat);
}
```

---

## File overview

```
src/main/java/com/example/myaddon/
  MyAddon.java              ← WindChatAddon entrypoint (start here)
  config/
    MyAddonConfig.java      ← JSON-backed config
  features/
    MyFeature.java          ← Example feature listening to chat
  gui/
    MyAddonConfigCategory.java  ← ClothConfig category builder
  command/
    MyAddonCommand.java     ← /myaddon command

src/main/resources/
  fabric.mod.json           ← Registers the "windchat" entrypoint
```
