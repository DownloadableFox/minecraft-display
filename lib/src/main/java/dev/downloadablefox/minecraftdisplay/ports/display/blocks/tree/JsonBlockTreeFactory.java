package dev.downloadablefox.minecraftdisplay.ports.display.blocks.tree;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.bukkit.Material;

import com.google.gson.Gson;

import dev.downloadablefox.minecraftdisplay.Plugin;

public class JsonBlockTreeFactory {
    private final static String blocks_json = "blocks.json";

    public BlockTree build(Plugin plugin) {
        var gson = new Gson();

        try (InputStream stream = plugin.getResource(blocks_json)) {
            if (stream == null) {
                Plugin.log.error("Failed to find blocks json file.");
                throw new AssertionError();
            }

            var reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
            BlockData blocks = gson.fromJson(reader, BlockData.class);

            return generate(blocks);
        } catch (IOException e) {
            e.printStackTrace();
        }

        throw new AssertionError();
    }

    private BlockTree generate(BlockData blocks) {
        var tree = new BlockTree();

        for (var block : blocks.getBlocks()) {
            var material = Material.matchMaterial(block.getId());
            if (material == null) {
                Plugin.log.warn("Failed to get material for " + block.getId());
                continue;
            }

            if (material.isSolid() && material.isBlock() && material.isOccluding()) {
                tree.insert((int) block.getColor(), material);
            } else {
                Plugin.log.warn("Ignored material: " + block.getId() + " as it is not a full block");
            }
        }

        return tree;
    }

    public class BlockData {
        private List<BlockInfo> blocks;

        // Getter
        public List<BlockInfo> getBlocks() {
            return blocks;
        }
    }

    public class BlockInfo {
        private String id;
        private long color;

        public String getId() {
            return id;
        }

        public long getColor() {
            return color;
        }
    }
}
