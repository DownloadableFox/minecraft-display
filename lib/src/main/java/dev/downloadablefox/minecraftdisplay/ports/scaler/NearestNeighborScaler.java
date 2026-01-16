package dev.downloadablefox.minecraftdisplay.ports.scaler;

import dev.downloadablefox.minecraftdisplay.core.Color;
import dev.downloadablefox.minecraftdisplay.core.Frame;
import dev.downloadablefox.minecraftdisplay.core.FrameScaler;

public class NearestNeighborScaler implements FrameScaler {
    @Override
    public Frame scale(Frame source_frame, int target_width, int target_height) {
        if (source_frame.width() == target_width && source_frame.height() == target_height) {
            return source_frame;
        }

        int source_width = source_frame.width();
        int source_height = source_frame.height();
        
        float x_ratio = (float) source_width / target_width;
        float y_ratio = (float) source_height / target_height;

        Color[] pixels = new Color[target_width * target_height];

        for (int y = 0; y < target_height; y++) {
            int source_y = (int) (y * y_ratio);
            
            for (int x = 0; x < target_width; x++) {
                int source_x = (int) (x * x_ratio);

                pixels[y * target_width + x] = source_frame.get(source_x, source_y);
            }
        }

        return new Frame(pixels, target_width, target_height);
    }
    
}
