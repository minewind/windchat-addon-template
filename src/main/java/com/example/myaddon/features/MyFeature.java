package com.example.myaddon.features;

import com.example.myaddon.MyAddon;
import com.windfire.windchat.api.IncomingMessage;
import com.windfire.windchat.api.WindChat;
import net.minecraft.network.chat.Component;

import java.util.regex.Pattern;

// The addon's actual work. Replace this with whatever your addon does.
//
// Two ways to see chat:
//  - onChat gets every line the game receives, even ones WindChat hides.
//    Use it to watch for things (drops, events, trades).
//  - onMessage gets each line just before WindChat shows it, and can
//    change it: restyle it, send it to Mentions, give it a sound, hide it.
public class MyFeature {

    // Copies lines with a keyword into the addon's tab.
    public void onChat(Component text, String plain) {
        if (!MyAddon.config.enabled) return;
        if (findKeyword(plain) == null) return;

        MyAddon.tab.post(text);
        if (MyAddon.config.playSound) WindChat.playSound(MyAddon.config.sound);
    }

    // Colors the keyword where the line shows in the normal tabs.
    public void onMessage(IncomingMessage message) {
        if (!MyAddon.config.enabled || !MyAddon.config.highlight) return;
        String keyword = findKeyword(message.plain());
        if (keyword == null) return;

        Integer rgb = parseColor(MyAddon.config.highlightColor);
        if (rgb == null) return;
        Pattern word = Pattern.compile("(?i)" + Pattern.quote(keyword));
        message.restyleMatches(word, style -> style.withColor(rgb).withBold(true));
    }

    // The first keyword in the line, or null.
    private static String findKeyword(String plain) {
        String lower = plain.toLowerCase();
        for (String keyword : MyAddon.config.keywords) {
            if (!keyword.isBlank() && lower.contains(keyword.toLowerCase())) return keyword;
        }
        return null;
    }

    private static Integer parseColor(String hex) {
        String clean = hex == null ? "" : hex.replace("#", "").trim();
        return clean.matches("[0-9a-fA-F]{6}") ? Integer.parseInt(clean, 16) : null;
    }
}
