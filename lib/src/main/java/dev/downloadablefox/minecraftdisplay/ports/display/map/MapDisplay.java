package dev.downloadablefox.minecraftdisplay.ports.display.map;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapView;

import dev.downloadablefox.minecraftdisplay.core.Color;
import dev.downloadablefox.minecraftdisplay.core.Display;
import dev.downloadablefox.minecraftdisplay.core.DisplayOptions;
import dev.downloadablefox.minecraftdisplay.core.FrameScaler;
import dev.downloadablefox.minecraftdisplay.core.Position;
import net.kyori.adventure.text.Component;

public class MapDisplay implements Display {
    private final List<MapView> maps = new ArrayList<>();
    private final DisplayOptions options;
    private final int columns;
    private final int rows;
    private final int width;
    private final int height;

    private final Color[] pixels;

    public MapDisplay(int columns, int rows, FrameScaler scaler) {
        this.columns = columns;
        this.rows = rows;
        this.width = columns * 128;
        this.height = rows * 128;

        this.options = new DisplayOptions(scaler, width, height);
        this.pixels = new Color[width * height];
    }

    public void setup(World world) {
        this.clear(); // The screen is initially cleared

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < columns; x++) {
                var map_view = Bukkit.createMap(world);

                // The basic renderer is cleared
                map_view
                    .getRenderers()
                    .clear();
                
                // The add rendered
                map_view.addRenderer(new InternalMapRenderer(this, x, y));

                // The map is finally added to the list
                maps.add(map_view);
            }
        }
    }

    public void getMaps(Player player) {
        var map_items = new ArrayList<ItemStack>();
        
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < columns; x++) {
                var map_view = maps.get(y * columns + x);

                // The item stack is created
                var map_item = new ItemStack(Material.FILLED_MAP);
                
                // The metadata of the item is modified
                var metadata = (MapMeta) map_item.getItemMeta();
                metadata.itemName(Component.text(String.format("column %d, row: %d", x, y)));
                metadata.setMapView(map_view);
                
                // The mapview is copied into the stack's metadata
                map_item.setItemMeta(metadata);
                map_items.add(map_item);
            }
        }

        for (final var map_item : map_items) {
            player.give(map_item);
        }
    }

    public Color getPixelForMap(int column, int row, int x, int y) {
        int pixels_x = column * 128 + x;
        int pixels_y = row * 128 + y;

        return this.pixels[pixels_y * width + pixels_x];
    }

    @Override
    public DisplayOptions getOptions() {
        return options;
    }

    @Override
    public void setPixel(Position position, Color color) {
        int x = position.x();
        int y = position.y();

        this.pixels[y * width + x] = color;
    }

    @Override
    public void clear() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                this.pixels[y * width + x] = new Color(0.0f, 0.0f, 0.0f);
            }
        }
    }

    @Override
    public void refresh() {
        // no-op
    }
}
