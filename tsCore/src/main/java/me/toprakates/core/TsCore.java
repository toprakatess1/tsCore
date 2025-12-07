package me.toprakates.core;

import me.toprakates.core.commands.HomeCommand;
import me.toprakates.core.commands.SetHomeCommand;
import me.toprakates.core.commands.TeamCommand;
import me.toprakates.core.managers.HomeManager;
import me.toprakates.core.managers.LanguageManager;
import me.toprakates.core.managers.TeamManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TsCore extends JavaPlugin {

    private static TsCore instance;

    private HomeManager homeManager;
    private TeamManager teamManager;
    private LanguageManager languageManager;

    @Override
    public void onEnable() {

        instance = this;

        saveDefaultConfig(); // config.yml oluştur

        // Dil sistemi yükleniyor
        languageManager = new LanguageManager(this);

        // JSON tabanlı home & team sistemleri
        homeManager = new HomeManager(this);
        teamManager = new TeamManager(this);

        // Komutlar
        getCommand("home").setExecutor(new HomeCommand(this));
        getCommand("sethome").setExecutor(new SetHomeCommand(this));
        getCommand("team").setExecutor(new TeamCommand(this));

        getLogger().info("tsCore has been ENABLED.");
    }

    @Override
    public void onDisable() {
        homeManager.save();
        teamManager.save();
        getLogger().info("tsCore has been DISABLED.");
    }

    public static TsCore getInstance() {
        return instance;
    }

    public HomeManager getHomeManager() {
        return homeManager;
    }

    public TeamManager getTeamManager() {
        return teamManager;
    }

    public LanguageManager getLang() {
        return languageManager;
    }
}
