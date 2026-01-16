package dev.downloadablefox.minecraftdisplay.ports.source.stream;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.function.Consumer;

import dev.downloadablefox.minecraftdisplay.Plugin;
import dev.downloadablefox.minecraftdisplay.core.Frame;
import dev.downloadablefox.minecraftdisplay.core.Source;

public class StreamSource implements Source {
    private final int width, height;
    private final FrameServer frame_server;
    private final FrameDecoder frame_decoder;

    private volatile Consumer<Frame> frame_listener;

    private Thread loop_thread;
    private volatile boolean should_stop;

    public StreamSource(int width, int height, FrameServer frame_server, FrameDecoder frame_decoder) {
        this.width = width;
        this.height = height;
        this.frame_server = frame_server;
        this.frame_decoder = frame_decoder;
    }

    public void start() {
        Plugin.log.info("Starting StreamSource...");
        loop_thread = new Thread(() -> loop());
        loop_thread.start();
    }

    public void shutdown() throws InterruptedException {
        should_stop = true;
        
        if (loop_thread != null) {
            Plugin.log.info("Awaiting for StreamSource thread to finish...");
            
            // Server shutdown
            try {
                frame_server.close();
            } catch (IOException e) {
                Plugin.log.warn("StreamSource found an error whilst stopping the server! This can be ignored though-");
            }

            // Thread join
            loop_thread.join();
        }
    }

    public void loop() {
        var buffer_size = frame_decoder.getBufferSize(width, height);
        var buffer = ByteBuffer.allocateDirect(buffer_size);

        try (frame_server) {
            frame_server.start();

            while (!should_stop) {
                if (frame_server.accept()) {
                    while (!should_stop) {
                        buffer.clear();

                        // The buffer is filled
                        if (!frame_server.read(buffer)) break;
                        buffer.flip();

                        if (frame_listener != null) {
                            var frame = frame_decoder.decode(width, height, buffer);
                            frame_listener.accept(frame);
                        }
                    }
                }
            }
        } catch (IOException e) {
            Plugin.log.error("StreamSource loop got error and has stopped!");
            e.printStackTrace();
        }
    }

    @Override
    public void setFrameListener(Consumer<Frame> frame_listener) {
        this.frame_listener = frame_listener;
    }
}
