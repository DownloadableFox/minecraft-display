package dev.downloadablefox.minecraftdisplay.ports.source.rainbow;

import java.time.Duration;
import java.util.function.Consumer;

import dev.downloadablefox.minecraftdisplay.Plugin;
import dev.downloadablefox.minecraftdisplay.core.ColorHelper;
import dev.downloadablefox.minecraftdisplay.core.Frame;
import dev.downloadablefox.minecraftdisplay.core.Source;

public class RainbowSource implements Source {
    private final int width;
    private final int height;
    private final int target_fps;

    private volatile Consumer<Frame> frame_listener;

    private Thread loop_thread;
    private volatile boolean should_stop;

    private double hue_offset;
    
    public RainbowSource(int width, int height, int target_fps) {
        this.width = width;
        this.height = height;
        this.target_fps = target_fps;
        this.hue_offset = 0.0;
    }

    public void start() {
        Plugin.log.info("Starting RainbowSource...");

        loop_thread = new Thread(() -> loop());
        loop_thread.start();
    }

    public void shutdown() throws InterruptedException {
        should_stop = true;
        
        if (loop_thread != null) {
            Plugin.log.info("Awaiting for RainbowSource thread to finish...");
            loop_thread.join();
        }
    }

    public void loop() {
        final long target_frame_time = 1_000_000_000L / target_fps;

        var last_time = System.nanoTime();

        while (!should_stop) {
            // frame timings
            var frame_start = System.nanoTime();

            // delta time calculation
            var now_time = System.nanoTime();
            var delta_time = (now_time - last_time) / 1_000_000_000.0;
            last_time = now_time;

            // the frame is generated
            var frame = generateFrame(delta_time);

            if (frame_listener != null) {
                frame_listener.accept(frame);
            }

            // sleeping
            var frame_end = System.nanoTime();
            var frame_duration = frame_end - frame_start;
            var sleep_time = target_frame_time - frame_duration;

            try {
                if (sleep_time > 0) {
                    Thread.sleep(Duration.ofNanos(sleep_time));
                }
            } catch (InterruptedException e) {
                Plugin.log.error("RainbowSource thread has been interrupted and has terminated.");

                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private Frame generateFrame(double delta_time) {
        hue_offset += delta_time * 0.2;
        hue_offset %= 1.0;

        int[] pixels = new int[width * height];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                var hue = (float) ((x / (double) width) + (y / (double) height) + hue_offset);
                hue %= 1.0;

                pixels[y * width + x] = HSVToRGB(hue, 1.0f, 1.0f);
            }
        }

        return new Frame(pixels, width, height);
    }

    // I copied this from the internet as I cannot be bothered
    private int HSVToRGB(float h, float s, float v) {
        float r, g, b;

        int i = (int) (h * 6);
        float f = h * 6 - i;
        float p = v * (1 - s);
        float q = v * (1 - f * s);
        float t = v * (1 - (1 - f) * s);

        switch (i % 6) {
            case 0 -> { r = v; g = t; b = p; }
            case 1 -> { r = q; g = v; b = p; }
            case 2 -> { r = p; g = v; b = t; }
            case 3 -> { r = p; g = q; b = v; }
            case 4 -> { r = t; g = p; b = v; }
            case 5 -> { r = v; g = p; b = q; }

            default -> throw new IllegalStateException();
        }

        return ColorHelper.intFromColor((int) (r * 255.0), (int) (g * 255.0), (int) (b * 255.0), 255);
    }

    @Override
    public void setFrameListener(Consumer<Frame> frame_listener) {
        this.frame_listener = frame_listener;
    }
    
}
