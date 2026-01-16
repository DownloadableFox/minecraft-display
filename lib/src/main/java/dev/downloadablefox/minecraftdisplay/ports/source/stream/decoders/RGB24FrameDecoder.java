package dev.downloadablefox.minecraftdisplay.ports.source.stream.decoders;

import java.nio.ByteBuffer;

import dev.downloadablefox.minecraftdisplay.core.Color;
import dev.downloadablefox.minecraftdisplay.core.Frame;
import dev.downloadablefox.minecraftdisplay.ports.source.stream.FrameDecoder;

public class RGB24FrameDecoder implements FrameDecoder {
    @Override
    public int getBufferSize(int width, int height) {
        return width * height * 3;
    }

    @Override
    public Frame decode(int width, int height, ByteBuffer buffer) {
        var pixels = new Color[width * height];
        var total_bytes = width * height * 3;

        var current_pixel = 0;
        for (int p = 0; p < total_bytes; p += 3) {
            float r = (buffer.get() & 0xFF) / 255.0f;
            float g = (buffer.get() & 0xFF) / 255.0f;
            float b = (buffer.get() & 0xFF) / 255.0f;

            pixels[current_pixel] = new Color(r, g, b);
            current_pixel++;
        }

        return new Frame(pixels, width, height);
    }
}
