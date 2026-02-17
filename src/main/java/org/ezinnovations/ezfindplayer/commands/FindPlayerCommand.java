package org.ezinnovations.ezfindplayer.commands;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FindPlayerCommand implements CommandExecutor, TabCompleter {

    private static final String USAGE = "&eUsage: /findplayer <player>";
    private static final String SUCCESS = "&aPlayer &f%player% &ais currently in world &f%world%";
    private static final String NOT_ONLINE = "&cPlayer &f%player% &cis not online.";
    private static final String CONSOLE_TARGET = "&cConsole cannot be used as a target player.";

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label,
                             @NotNull String[] args) {
        if (args.length != 1) {
            sender.sendMessage(colorize(USAGE));
            return true;
        }

        String targetName = args[0];
        if (targetName.equalsIgnoreCase("console")) {
            sender.sendMessage(colorize(CONSOLE_TARGET));
            return true;
        }

        Player target = Bukkit.getPlayerExact(targetName);
        if (target == null) {
            target = Bukkit.getPlayer(targetName);
        }

        if (target == null) {
            sender.sendMessage(colorize(NOT_ONLINE.replace("%player%", targetName)));
            return true;
        }

        sender.sendMessage(colorize(
                SUCCESS.replace("%player%", target.getName())
                        .replace("%world%", target.getWorld().getName())
        ));

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command,
                                                 @NotNull String alias, @NotNull String[] args) {
        if (args.length != 1) {
            return List.of();
        }

        String partial = args[0].toLowerCase(Locale.ROOT);
        return Bukkit.getOnlinePlayers().stream()
                .map(Player::getName)
                .filter(name -> name.toLowerCase(Locale.ROOT).startsWith(partial))
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .collect(Collectors.toList());
    }

    private String colorize(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
}
