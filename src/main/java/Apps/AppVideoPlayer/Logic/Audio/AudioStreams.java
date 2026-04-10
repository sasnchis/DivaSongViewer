package Apps.AppVideoPlayer.Logic.Audio;

import java.util.ArrayList;

public class AudioStreams {
    public ArrayList<AudioInfo> streams;

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Streams:").append("\n");
        streams.forEach(stream -> builder.append(stream).append("\n"));
        return builder.toString();
    }
}
