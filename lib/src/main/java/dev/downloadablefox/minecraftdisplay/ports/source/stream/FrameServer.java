package dev.downloadablefox.minecraftdisplay.ports.source.stream;

import java.io.IOException;
import java.nio.ByteBuffer;

public interface FrameServer extends AutoCloseable {
    void start() throws IOException;
    boolean accept() throws IOException;
    boolean read(ByteBuffer buffer) throws IOException;
    void close() throws IOException;
}
