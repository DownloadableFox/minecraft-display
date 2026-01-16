package dev.downloadablefox.minecraftdisplay.ports.source.stream;

import java.nio.ByteBuffer;

import dev.downloadablefox.minecraftdisplay.core.Frame;

public interface FrameDecoder {
    int getBufferSize(int width, int height);
    Frame decode(int width, int height, ByteBuffer buffer);
}