package dev.downloadablefox.minecraftdisplay.core;

import java.util.function.Consumer;

public interface Source {
    void setFrameListener(Consumer<Frame> frame_listener);
}