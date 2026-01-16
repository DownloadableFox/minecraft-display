package dev.downloadablefox.minecraftdisplay.ports.source.stream.servers;

import java.io.IOException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.file.Files;
import java.nio.file.Path;

import dev.downloadablefox.minecraftdisplay.Plugin;
import dev.downloadablefox.minecraftdisplay.ports.source.stream.FrameServer;

public class UnixFrameServer implements FrameServer {
    private final Path socket_path;
    private ServerSocketChannel server_channel;
    private SocketChannel client_channel;

    public UnixFrameServer(Path socket_path) {
        this.socket_path = socket_path;
    }

    @Override
    public void start() throws IOException {
        Files.deleteIfExists(socket_path);

        Plugin.log.info("UnixFrameServer started...");
        this.server_channel = ServerSocketChannel.open(StandardProtocolFamily.UNIX);
        this.server_channel.bind(UnixDomainSocketAddress.of(socket_path));
    }

    @Override
    public boolean accept() throws IOException {
        if (client_channel != null) client_channel.close();
        
        client_channel = server_channel.accept();
        return client_channel != null;
    }

    @Override
    public boolean read(ByteBuffer buffer) throws IOException {
        while (buffer.hasRemaining()) {
            int read = client_channel.read(buffer);
            if (read == -1) return false; // Stream ended
        }

        return true;
    }

    @Override
    public void close() throws IOException {
        if (client_channel != null) client_channel.close();
        if (server_channel != null) server_channel.close();

        Files.deleteIfExists(socket_path);
    }
    
}
