# Minecraft Display
The following code is a Minecraft 1.21.11 paper plugin that allows for minecraft displays on servers.
The plugin doesn't have a way to play videos from a specific source like YouTube, how ever, it was specifically
made with the intention of being extensible. You can add any source you'd want, as well as any encoding and any
scalailing algorithm you'd possibly like. Right now, the output of the plugin is meant to be played using maps,
but it can also be extended to draw whatever you want with blocks or block entities, there's no limit.

The default source is an RGB24 raw stream into a Unix socket. To test you can use the following command:

```
ffmpeg -re -stream_loop -1 -i <input-file> -f rawvideo -pix_fmt rgb24 -s 1920x1080 unix:/tmp/mcdisplay.sock
```

FFmpeg is good at translating every possible video source including webp, mp4, mkv and even gifs, so you can replace the input file with anything you'd want.

Executing `/mapdisplay <width> <height>` will create maps for the display. You can have several displays at the same time.