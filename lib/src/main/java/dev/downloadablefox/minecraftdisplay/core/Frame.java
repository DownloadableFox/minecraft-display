package dev.downloadablefox.minecraftdisplay.core;

import java.util.Objects;

public record Frame(int[] pixels, int width, int height) {
    private static final int[] blank = { 0xFF000000 };

    public Frame {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("width and height must be positive");
        }

        Objects.requireNonNull(pixels, "pixels must not be null");

        if (pixels.length != width * height) {
            throw new IllegalArgumentException(
                "Pixel list size must be width * height (" +
                (width * height) + "), but was " + pixels.length
            );
        }
    }

    public static Frame empty() {
        return new Frame(blank, 1, 1);
    }

    private void validateBounds(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IndexOutOfBoundsException(
                "Coordinates out of bounds: (" + x + ", " + y + ")"
            );
        }
    }

    public int get(int x, int y) {
        validateBounds(x, y);
        return pixels[y * width + x];
    }
}
