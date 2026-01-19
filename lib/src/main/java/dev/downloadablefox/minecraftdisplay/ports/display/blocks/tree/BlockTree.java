package dev.downloadablefox.minecraftdisplay.ports.display.blocks.tree;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.bukkit.Material;

import dev.downloadablefox.minecraftdisplay.core.ColorHelper;

public class BlockTree {
    private Optional<BlockTreeNode> root = Optional.empty();
    private final Map<Integer, Material> search_cache = new HashMap<>();

    public void insert(int color, Material material) {
        if (root.isEmpty()) {
            root = Optional.of(new BlockTreeNode(color, material));
            return;
        }

        search_cache.clear(); // cache is removed

        int depth = 0;
        var parent_node = root.get();
        var new_node = new BlockTreeNode(color, material);
        
        while (true) {
            var parent_value = parent_node.getAxis(depth);
            var child_value = new_node.getAxis(depth);

            Optional<BlockTreeNode> possible_parent;
            if (parent_value > child_value) {
                possible_parent = parent_node.getLeft();
            } else {
                possible_parent = parent_node.getRight();
            }

            if (possible_parent.isPresent()) {
                parent_node = possible_parent.get();
                depth++;
            } else {
                if (parent_value > child_value) {
                    parent_node.setLeft(new_node);
                } else {
                    parent_node.setRight(new_node);
                }

                break;
            }
        }
    }

    public Material find(int target_color) {
        if (root.isEmpty()) return null;

        if (search_cache.containsKey(target_color)) {
            return search_cache.get(target_color);
        }

        int target_r = ColorHelper.colorFromInt(target_color, ColorHelper.RED_CHANNEL);
        int target_g = ColorHelper.colorFromInt(target_color, ColorHelper.GREEN_CHANNEL);
        int target_b = ColorHelper.colorFromInt(target_color, ColorHelper.BLUE_CHANNEL);
        int[] target = {target_r, target_g, target_b};

        Material nearest = find(root.get(), target, 0, root.get()).getMaterial();
        search_cache.put(target_color, nearest);

        return nearest;
    }

    private BlockTreeNode find(BlockTreeNode node, int[] target, int depth, BlockTreeNode best) {
        if (node == null) return best;

        int axis = depth % 3;
        int target_value = target[axis];
        int node_value = node.getAxis(depth);

        double current_distance = distance(node, target);
        double best_distance = distance(best, target);

        if (current_distance < best_distance) {
            best = node;
            best_distance = current_distance;
        }

        BlockTreeNode near = target_value < node_value ? node.getLeft().orElse(null) : node.getRight().orElse(null);
        BlockTreeNode far = target_value < node_value ? node.getRight().orElse(null) : node.getLeft().orElse(null);
        best = find(near, target, depth + 1, best);
        
        long plane_dist = (long) target_value - node_value;
        if (plane_dist * plane_dist < distance(best, target)) {
            best = find(far, target, depth + 1, best);
        }

        return best;
    }

    private double distance(BlockTreeNode node, int[] target) {
        double dr = node.getAxis(0) - target[0];
        double dg = node.getAxis(1) - target[1];
        double db = node.getAxis(2) - target[2];

        // Apparently human vision is weird af, so this weighted
        // equations approximates the distance between colors closer than
        // what we expect.
        // return (dr * dr * 0.3) + (dg * dg * 0.59) + (db * db * 0.11);

        return dr * dr + dg * dg + db * db;
    }
}
