package dev.downloadablefox.minecraftdisplay.core;

public record DisplayOptions(
    FrameScaler scaler,
    int width,
    int height
) {
    // helper to call the scaler with the settings
    public Frame scale(Frame frame) {
        return scaler.scale(frame, width, height);
    }
}
