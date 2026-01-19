package dev.downloadablefox.minecraftdisplay;

import java.nio.file.Path;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import dev.downloadablefox.minecraftdisplay.commands.BlocksDisplayCommand;
import dev.downloadablefox.minecraftdisplay.commands.MapDisplayCommand;
import dev.downloadablefox.minecraftdisplay.core.DisplayManager;
import dev.downloadablefox.minecraftdisplay.ports.display.blocks.tree.BlockTree;
import dev.downloadablefox.minecraftdisplay.ports.display.blocks.tree.JsonBlockTreeFactory;
import dev.downloadablefox.minecraftdisplay.ports.source.stream.FrameDecoder;
import dev.downloadablefox.minecraftdisplay.ports.source.stream.FrameServer;
import dev.downloadablefox.minecraftdisplay.ports.source.stream.StreamSource;
import dev.downloadablefox.minecraftdisplay.ports.source.stream.decoders.RGB24FrameDecoder;
import dev.downloadablefox.minecraftdisplay.ports.source.stream.servers.UnixFrameServer;

public class Plugin extends JavaPlugin {
    public static final String plugin_name = "MinecraftDisplay";
    public static final Logger log = LoggerFactory.getLogger(plugin_name);

    private static JsonBlockTreeFactory tree_factory = new JsonBlockTreeFactory();
    public static BlockTree block_tree;

    private static FrameDecoder rgb24_decoder = new RGB24FrameDecoder();
    private static FrameServer frame_server = new UnixFrameServer(Path.of("/tmp/mcdisplay.sock"));
    private static StreamSource stream_source = new StreamSource(240, 135, frame_server, rgb24_decoder);
    public static DisplayManager display_manager = new DisplayManager(stream_source);

    @Override
    public void onEnable() {
        log.info("Configuring block tree...");
        block_tree = tree_factory.build(this);

        // Setup
        log.info("Configuring sources and display manager...");
        display_manager.setup();
        stream_source.start();

        // Command configuration
        getCommand("mapdisplay").setExecutor(new MapDisplayCommand());
        getCommand("blockdisplay").setExecutor(new BlocksDisplayCommand());

        // Event configuration
        Bukkit.getScheduler().runTaskTimer(this, this::onTick, 0L, 1L);
    }

    public void onTick() {
        display_manager.update();
    }

    @Override
    public void onDisable() {
        try {
            stream_source.shutdown();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}