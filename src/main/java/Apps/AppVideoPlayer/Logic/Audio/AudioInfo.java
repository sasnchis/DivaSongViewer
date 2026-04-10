package Apps.AppVideoPlayer.Logic.Audio;

import com.google.gson.annotations.SerializedName;

public class AudioInfo {
    @SerializedName("sample_rate")
    public int sampleRate;
    @SerializedName("channels")
    public int channels;
    @SerializedName("channel_layout")
    public String channelLayout;
    @SerializedName("duration")
    public double duration;
    @SerializedName("codec_name")
    public String codec;
    @SerializedName("bit_rate")
    public int bitRate;

    @Override
    public String toString() {
        return "AudioInfo{" +
                "sampleRate=" + sampleRate +
                ", channels=" + channels +
                ", channelLayout='" + channelLayout + '\'' +
                ", duration=" + duration +
                ", codec='" + codec + '\'' +
                ", bitRate=" + bitRate +
                '}';
    }
}
