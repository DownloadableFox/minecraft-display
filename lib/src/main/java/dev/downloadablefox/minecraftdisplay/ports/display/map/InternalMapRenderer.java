package dev.downloadablefox.minecraftdisplay.ports.display.map;

import java.awt.Color;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;

import dev.downloadablefox.minecraftdisplay.core.ColorHelper;

class InternalMapRenderer extends MapRenderer {
    private final MapDisplay parent;
    private final int column;
    private final int row;
    
    public InternalMapRenderer(MapDisplay parent, int column, int row) {
        this.parent = parent;
        this.column = column;
        this.row = row;
    }

    @Override
    public void render(MapView view, MapCanvas canvas, Player Player) {
        for (int y = 0; y < 128; y++) {
            for (int x = 0; x < 128; x++) {
                var color = parent.getPixelForMap(column, row, x, y);
                var r = ColorHelper.colorFromInt(color, ColorHelper.RED_CHANNEL);
                var g = ColorHelper.colorFromInt(color, ColorHelper.GREEN_CHANNEL);
                var b = ColorHelper.colorFromInt(color, ColorHelper.BLUE_CHANNEL);

                canvas.setPixelColor(x, y, new Color(r, g, b));
            }
        }
    }
}