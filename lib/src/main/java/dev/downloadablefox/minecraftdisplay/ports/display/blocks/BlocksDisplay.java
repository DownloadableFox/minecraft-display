package dev.downloadablefox.minecraftdisplay.ports.display.blocks;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

import dev.downloadablefox.minecraftdisplay.core.Display;
import dev.downloadablefox.minecraftdisplay.core.DisplayOptions;
import dev.downloadablefox.minecraftdisplay.ports.display.blocks.tree.BlockTree;
import dev.downloadablefox.minecraftdisplay.ports.scaler.NearestNeighborScaler;

public class BlocksDisplay implements Display {
    private final int width, height;
    private final int x, y, z;
    private final World world;
    private final BlockTree block_tree;

    public BlocksDisplay(int width, int height, int x, int y, int z,  World world, BlockTree block_tree) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.z = z;
        this.world = world;
        this.block_tree = block_tree;

        this.clear(); // platform building
    }

    @Override
    public DisplayOptions getOptions() {
        return new DisplayOptions(new NearestNeighborScaler(), width, height);
    }

    @Override
    public void setPixel(int x, int z, int color) {
        Material material = block_tree.find(color);
        if (material == null) return;

        var real_x = this.x + x;
        var real_z = this.z + z;

        world.setType(new Location(world, real_x, y + 1, real_z), material);
    }

    @Override
    public void clear() {
        for (int zo = 0; zo < height; zo++) {
            for (int xo = 0; xo < width; xo++) {
                var real_x = xo + x;
                var real_z = zo + z;

                world.setType(new Location(world, real_x, y, real_z), Material.BEDROCK);
                world.setType(new Location(world, real_x, y + 1, real_z), Material.OBSIDIAN);
            }
        }
    }

    @Override
    public void refresh() {
        // No-op
    }
}
