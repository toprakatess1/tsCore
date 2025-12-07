package me.toprakates.core.managers;

import com.google.gson.reflect.TypeToken;
import me.toprakates.core.TsCore;
import me.toprakates.core.models.TeamData;
import me.toprakates.core.utils.JsonFile;
import org.bukkit.entity.Player;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.UUID;

public class TeamManager {

    private final TsCore plugin;
    private final JsonFile file;
    private HashMap<String, TeamData> teams;

    public TeamManager(TsCore plugin) {
        this.plugin = plugin;
        this.file = new JsonFile(plugin.getDataFolder(), "teams.json");

        Type type = new TypeToken<HashMap<String, TeamData>>() {}.getType();
        this.teams = file.load(type);
        if (teams == null) teams = new HashMap<>();
    }

    public boolean hasTeam(Player p) {
        String uuid = p.getUniqueId().toString();
        return teams.values().stream().anyMatch(t -> t.leader.equals(uuid) || t.members.contains(uuid));
    }

    public String getPlayerTeam(Player p) {
        String uuid = p.getUniqueId().toString();
        for (String name : teams.keySet()) {
            TeamData t = teams.get(name);
            if (t.leader.equals(uuid) || t.members.contains(uuid)) return name;
        }
        return null;
    }

    public boolean isLeader(Player p) {
        String uuid = p.getUniqueId().toString();
        String team = getPlayerTeam(p);
        if (team == null) return false;
        return teams.get(team).leader.equals(uuid);
    }

    public void createTeam(Player p, String name) {
        TeamData t = new TeamData();
        t.leader = p.getUniqueId().toString();
        teams.put(name.toLowerCase(), t);
        save();
    }

    public void invite(Player leader, Player target) {
        String team = getPlayerTeam(leader);
        if (team == null) return;

        TeamData t = teams.get(team);

        if (!t.invites.contains(target.getUniqueId().toString())) {
            t.invites.add(target.getUniqueId().toString());
            save();
        }
    }

    public boolean addMember(Player target, String teamName) {
        TeamData t = teams.get(teamName);
        if (t == null) return false;

        String uuid = target.getUniqueId().toString();
        if (t.invites.contains(uuid)) {
            t.invites.remove(uuid);
            t.members.add(uuid);
            save();
            return true;
        }
        return false;
    }

    public void disband(Player p) {
        String team = getPlayerTeam(p);
        if (team == null) return;
        teams.remove(team);
        save();
    }

    public void leave(Player p) {
        String team = getPlayerTeam(p);
        if (team == null) return;

        TeamData t = teams.get(team);
        t.members.remove(p.getUniqueId().toString());
        save();
    }

    public void save() {
        file.save(teams);
    }
}
