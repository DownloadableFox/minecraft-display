package dev.downloadablefox.minecraftdisplay.core;

public interface Display {
    DisplayOptions getOptions();
    void setPixel(int x, int y, int color);
    void clear();
    void refresh();
}
