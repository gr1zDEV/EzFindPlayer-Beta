package org.ezinnovations.ezfindplayer;

import org.ezinnovations.ezfindplayer.commands.FindPlayerCommand;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class EZFindPlayer extends JavaPlugin {

    @Override
    public void onEnable() {
        FindPlayerCommand findPlayerCommand = new FindPlayerCommand();
        registerCommand("findplayer", findPlayerCommand);
    }

    private void registerCommand(String name, FindPlayerCommand command) {
        PluginCommand pluginCommand = getCommand(name);
        if (pluginCommand == null) {
            getLogger().severe("Failed to register command: " + name);
            return;
        }

        pluginCommand.setExecutor(command);
        pluginCommand.setTabCompleter(command);
    }
}
