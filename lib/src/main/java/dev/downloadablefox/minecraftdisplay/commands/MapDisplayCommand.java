package dev.downloadablefox.minecraftdisplay.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import dev.downloadablefox.minecraftdisplay.Plugin;
import dev.downloadablefox.minecraftdisplay.ports.display.map.MapDisplay;
import dev.downloadablefox.minecraftdisplay.ports.scaler.NearestNeighborScaler;

public class MapDisplayCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length < 2) {
            sender.sendMessage("§cUsage: /mapdisplay <width> <height>");
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        int width = Integer.parseInt(args[0]);
        int height = Integer.parseInt(args[1]);

        // Source configuration
        var map_display = new MapDisplay(width, height, new NearestNeighborScaler());
        map_display.setup(player.getWorld());

        // Source registering
        Plugin.display_manager.register(map_display);

        // The maps are given to the player
        map_display.getMaps(player);

        player.sendMessage("Map display was created!");
        return true;
    }
    
}
