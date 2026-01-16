package dev.downloadablefox.minecraftdisplay.core;

public class ColorHelper {
    public static int ALPHA_CHANNEL = 24;
    public static int RED_CHANNEL = 16;
    public static int GREEN_CHANNEL = 8;
    public static int BLUE_CHANNEL = 0;

    public static int colorFromInt(int rgba, int channel) {
        return (rgba >> channel) & 0xFF;
    }

    public static int intFromColor(int r, int g, int b, int a) {
        return (a << ALPHA_CHANNEL) | (r << RED_CHANNEL) | (g << GREEN_CHANNEL) | (b << BLUE_CHANNEL);
    }
}
