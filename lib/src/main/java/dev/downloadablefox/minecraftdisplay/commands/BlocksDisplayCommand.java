package dev.downloadablefox.minecraftdisplay.commands;

import org.bukkit.Location;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;

import dev.downloadablefox.minecraftdisplay.Plugin;
import dev.downloadablefox.minecraftdisplay.ports.display.blocks.BlocksDisplay;

public class BlocksDisplayCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length < 2) {
            sender.sendMessage("§cUsage: /mapdisplay <width> <height>");
            return true;
        }

        int width = Integer.parseInt(args[0]);
        int height = Integer.parseInt(args[1]);

        Location location;
        if (sender instanceof Entity entity) {
            location = entity.getLocation();
        } else if (sender instanceof BlockCommandSender blockSender) {
            location = blockSender.getBlock().getLocation();
        } else {
            sender.sendMessage("Failed to get sender's position!");
            Plugin.log.info("Failed to get sender's position!");
            return false;
        }

        // Source configuration
        var blocks_display = new BlocksDisplay(width, height, (int) location.getX(), (int) location.getY(), (int) location.getZ(), location.getWorld(), Plugin.block_tree);

        // Source registering
        Plugin.display_manager.register(blocks_display);

        sender.sendMessage("Block display has been created!");
        return true;
    }
    
}