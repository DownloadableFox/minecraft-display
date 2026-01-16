package dev.downloadablefox.minecraftdisplay.ports.display.map;

import org.bukkit.entity.Player;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;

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
                canvas.setPixelColor(x, y, new java.awt.Color(color.r(), color.g(), color.b()));
            }
        }
    }
}