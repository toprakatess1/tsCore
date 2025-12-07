package me.toprakates.core.managers;

import me.toprakates.core.TsCore;
import org.bukkit.ChatColor;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class LanguageManager {

    private final TsCore plugin;
    private final HashMap<String, String> langMap = new HashMap<>();

    public LanguageManager(TsCore plugin) {
        this.plugin = plugin;
        load();
    }

    public void load() {
        langMap.clear();

        String lang = plugin.getConfig().getString("language", "en");
        File file = new File(plugin.getDataFolder(), "lang/" + lang + ".txt");

        if (!file.exists()) {
            plugin.saveResource("lang/" + lang + ".txt", false);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.contains(":")) continue;

                String key = line.split(":")[0].trim();
                String value = line.substring(line.indexIndexOf(":") + 1).trim();

                value = ChatColor.translateAlternateColorCodes('&', value);

                langMap.put(key, value);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String get(String key) {
        return langMap.getOrDefault(key, key);
    }
}
