package dev.downloadablefox.minecraftdisplay.core;

public interface Display {
    DisplayOptions getOptions();
    void setPixel(Position position, Color color);
    void clear();
    void refresh();
}
