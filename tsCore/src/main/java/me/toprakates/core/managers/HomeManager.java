package me.toprakates.core.managers;

import com.google.gson.reflect.TypeToken;
import me.toprakates.core.TsCore;
import me.toprakates.core.models.HomeData;
import me.toprakates.core.utils.JsonFile;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.lang.reflect.Type;
import java.util.HashMap;

public class HomeManager {

    private final TsCore plugin;
    private final JsonFile file;
    private HashMap<String, HomeData> data;

    public HomeManager(TsCore plugin) {
        this.plugin = plugin;

        this.file = new JsonFile(plugin.getDataFolder(), "homes.json");

        Type type = new TypeToken<HashMap<String, HomeData>>() {}.getType();
        this.data = file.load(type);

        if (data == null) data = new HashMap<>();
    }

    private HomeData getOrCreate(Player p) {
        return data.computeIfAbsent(p.getUniqueId().toString(), k -> new HomeData());
    }

    public boolean hasHome(Player p, String id) {
        HomeData hd = data.get(p.getUniqueId().toString());
        return hd != null && hd.homes.containsKey(id);
    }

    public void setHome(Player p, String id, Location loc) {
        HomeData hd = getOrCreate(p);
        hd.homes.put(id, HomeData.HomeLocation.fromLocation(loc));
        if (hd.active == null) hd.active = id;
        save();
    }

    public Location getHome(Player p, String id) {
        HomeData hd = data.get(p.getUniqueId().toString());
        if (hd == null) return null;

        HomeData.HomeLocation h = hd.homes.get(id);
        if (h == null) return null;

        return h.toLocation();
    }

    public String getActiveHome(Player p) {
        HomeData hd = data.get(p.getUniqueId().toString());
        return hd == null ? null : hd.active;
    }

    public void setActiveHome(Player p, String id) {
        HomeData hd = getOrCreate(p);
        hd.active = id;
        save();
    }

    public HashMap<String, HomeData.HomeLocation> getHomes(Player p) {
        HomeData hd = data.get(p.getUniqueId().toString());
        return hd == null ? new HashMap<>() : hd.homes;
    }

    public void save() {
        file.save(data);
    }
}
