package dev.downloadablefox.minecraftdisplay.core;

import java.util.ArrayList;
import java.util.List;

public class DisplayManager {
    private final Source source;
    private final List<Display> displays = new ArrayList<>();
    private volatile Frame last_frame = Frame.empty();

    public DisplayManager(Source source) {
        this.source = source;
    }

    public void setup() {
        source.setFrameListener(frame -> last_frame = frame);
    }

    public void update() {
        for (final var display : displays) {
            var options = display.getOptions();
            var frame = options.scale(last_frame);
            
            for (int y = 0; y < options.height(); y++) {
                for (int x = 0; x < options.width(); x++) {
                    var position = new Position(x, y);
                    var color = frame.get(position);

                    display.setPixel(position, color);
                }
            }

            display.refresh();
        }
    }

    public void register(Display display) {
        displays.add(display);
    }
}
