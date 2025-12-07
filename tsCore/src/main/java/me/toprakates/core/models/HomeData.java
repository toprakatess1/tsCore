package me.toprakates.core.models;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import java.util.HashMap;

public class HomeData {

    public String active; // aktif home ID
    public HashMap<String, HomeLocation> homes = new HashMap<>();

    public static class HomeLocation {
        public double x, y, z;
        public float yaw, pitch;
        public String world;

        public Location toLocation() {
            return new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
        }

        public static HomeLocation fromLocation(Location loc) {
            HomeLocation hl = new HomeLocation();
            hl.x = loc.getX();
            hl.y = loc.getY();
            hl.z = loc.getZ();
            hl.yaw = loc.getYaw();
            hl.pitch = loc.getPitch();
            hl.world = loc.getWorld().getName();
            return hl;
        }
    }
}
