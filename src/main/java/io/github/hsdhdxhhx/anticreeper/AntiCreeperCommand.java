package io.github.hsdhdxhhx.anticreeper;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class AntiCreeperCommand implements CommandExecutor, TabCompleter {

    private static final List<String> SUBCOMMANDS = List.of("status", "reload");

    private final AntiCreeperGriefPlugin plugin;

    public AntiCreeperCommand(AntiCreeperGriefPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (!sender.hasPermission("anticreeper.admin")) {
            sender.sendMessage(Component.text("You do not have permission to use this command.", NamedTextColor.RED));
            return true;
        }

        if (args.length == 0) {
            sendUsage(sender, label);
            return true;
        }

        String sub = args[0].toLowerCase(Locale.ROOT);
        switch (sub) {
            case "status" -> sendStatus(sender);
            case "reload" -> {
                plugin.reloadGriefConfig();
                sender.sendMessage(Component.text("AntiCreeperGrief configuration reloaded.", NamedTextColor.GREEN));
            }
            default -> sendUsage(sender, label);
        }
        return true;
    }

    @Override
    public @NotNull List<String> onTabComplete(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (!sender.hasPermission("anticreeper.admin")) {
            return Collections.emptyList();
        }
        if (args.length == 1) {
            String prefix = args[0].toLowerCase(Locale.ROOT);
            return SUBCOMMANDS.stream()
                    .filter(s -> s.startsWith(prefix))
                    .toList();
        }
        return Collections.emptyList();
    }

    private void sendUsage(CommandSender sender, String label) {
        sender.sendMessage(Component.text("Usage: /" + label + " <status|reload>", NamedTextColor.YELLOW));
    }

    private void sendStatus(CommandSender sender) {
        GriefConfig config = plugin.getGriefConfig();
        sender.sendMessage(Component.text("AntiCreeperGrief Status:", NamedTextColor.GOLD));
        sendToggle(sender, "Creeper block damage prevented", config.isPreventCreeperBlockDamage());
        sendToggle(sender, "Creeper entity damage kept", config.isKeepCreeperEntityDamage());
        sendToggle(sender, "Enderman pickup prevented", config.isPreventEndermanPickup());
        sendToggle(sender, "Ghast block damage prevented", config.isPreventGhastBlockDamage());
        sendToggle(sender, "Wither block damage prevented", config.isPreventWitherBlockDamage());
        sendToggle(sender, "Ravager block break prevented", config.isPreventRavagerBlockBreak());
        sendToggle(sender, "Mob farmland trample prevented", config.isPreventFarmlandTrampleMobs());
        sendToggle(sender, "Player farmland trample prevented", config.isPreventFarmlandTramplePlayers());

        List<String> disabled = config.getDisabledWorlds();
        String worldsText = disabled.isEmpty() ? "none" : String.join(", ", disabled);
        sender.sendMessage(
                Component.text(" - Disabled worlds: ", NamedTextColor.GRAY)
                        .append(Component.text(worldsText, NamedTextColor.WHITE))
        );
    }

    private void sendToggle(CommandSender sender, String label, boolean value) {
        sender.sendMessage(
                Component.text(" - " + label + ": ", NamedTextColor.GRAY)
                        .append(Component.text(String.valueOf(value), value ? NamedTextColor.GREEN : NamedTextColor.RED))
        );
    }
}
