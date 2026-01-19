package dev.downloadablefox.minecraftdisplay.ports.display.blocks.tree;

import java.util.Optional;

import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;

import dev.downloadablefox.minecraftdisplay.core.ColorHelper;

public class BlockTreeNode {
    private final int r, g, b;
    private final Material material;

    private Optional<BlockTreeNode> left, right;

    public BlockTreeNode(int color, Material material) {
        this(
            ColorHelper.colorFromInt(color, ColorHelper.RED_CHANNEL),
            ColorHelper.colorFromInt(color, ColorHelper.GREEN_CHANNEL),
            ColorHelper.colorFromInt(color, ColorHelper.BLUE_CHANNEL),
            material
        );
    }

    public BlockTreeNode(int r, int g, int b, Material material) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.material = material;

        this.left = Optional.empty();
        this.right = Optional.empty();
    }

    void setLeft(@NotNull BlockTreeNode left) {
        this.left = Optional.of(left);
    }

    Optional<BlockTreeNode> getLeft() {
        return left;
    }

    void setRight(@NotNull BlockTreeNode right) {
        this.right = Optional.of(right);
    }

    Optional<BlockTreeNode> getRight() {
        return right;
    }

    public int getColor() {
        return ColorHelper.intFromColor(r, g, b, 255);
    }

    public Material getMaterial() {
        return material;
    }

    public int getAxis(int axis) {
        switch (axis % 3) {
            case 0:
                return this.r;
            case 1:
                return this.g;
            case 2:
                return this.b;
        };

        throw new AssertionError(); // unreachable
    }
}
