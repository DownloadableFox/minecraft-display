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

    public static double distance(int a, int b) {
        var dr = colorFromInt(a, RED_CHANNEL) - colorFromInt(b, RED_CHANNEL);
        var dg = colorFromInt(a, GREEN_CHANNEL) - colorFromInt(b, GREEN_CHANNEL);
        var db = colorFromInt(a, BLUE_CHANNEL) - colorFromInt(b, BLUE_CHANNEL);

        return Math.sqrt(dr * dr + dg * dg + db * db);
    }
}
