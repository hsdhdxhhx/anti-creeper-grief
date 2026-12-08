package io.github.hsdhdxhhx.anticreeper;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class AntiCreeperGriefPlugin extends JavaPlugin {

    private GriefConfig griefConfig;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadGriefConfig();

        getServer().getPluginManager().registerEvents(new GriefListener(this), this);

        PluginCommand command = getCommand("anticreeper");
        if (command != null) {
            AntiCreeperCommand executor = new AntiCreeperCommand(this);
            command.setExecutor(executor);
            command.setTabCompleter(executor);
        }
    }

    public void reloadGriefConfig() {
        reloadConfig();
        this.griefConfig = GriefConfig.from(getConfig());
    }

    public GriefConfig getGriefConfig() {
        return griefConfig;
    }
}
