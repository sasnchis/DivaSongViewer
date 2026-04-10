package Apps.AppVideoPlayer.Logic.Audio;

//import LogicAndObjects.LogsAndNotifications.LogLevel;
//import LogicAndObjects.LogsAndNotifications.LogType;
//import LogicAndObjects.LogsAndNotifications.LogWorker;
//import org.bytedeco.javacv.FFmpegFrameGrabber;
//import org.bytedeco.javacv.Frame;
//import org.bytedeco.javacv.FrameGrabber;
//
//import java.io.File;
//import java.io.InputStream;
//import java.nio.ByteBuffer;
//import java.nio.ShortBuffer;
//import java.util.HashMap;

public class MusicFFmpegJavaCV {
//    private FFmpegFrameGrabber grabber;
//    private AudioInfo audioInfo;
//
//    public MusicFFmpegJavaCV(String filePath) throws FFmpegFrameGrabber.Exception {
//        grabber = new FFmpegFrameGrabber(filePath);
//        grabber.start();
//        audioInfo = new AudioInfo();
//        audioInfo.bitRate = grabber.getAudioBitrate();
//        audioInfo.channels = grabber.getAudioChannels();
//        audioInfo.codec = grabber.getAudioCodecName();
//        audioInfo.duration = grabber.getLengthInTime();
//        audioInfo.sampleRate = grabber.getSampleRate();
//
//    }
//
//    public MusicFFmpegJavaCV(File file) throws FFmpegFrameGrabber.Exception {
//        this(file.getPath());
//    }
//
//    /**
//     * For testing
//     * @return music information
//     */
//    public String getInfo() {
//        StringBuilder builder = new StringBuilder();
//        builder.append("Audio channels: " + grabber.getAudioChannels()).append("\n");
//        builder.append("Audio codec: " + grabber.getAudioCodec()).append("\n");
//        builder.append("Audio sampling rate: " + grabber.getSampleRate());
//        return builder.toString();
//    }
//
//    public HashMap<Long, byte[]> getTimeAudioMap() throws FrameGrabber.Exception {
//        HashMap<Long, byte[]> output = new HashMap<>();
//        Frame capturedFrame;
//        while ((capturedFrame = grabber.grab()) != null) {
//                if (capturedFrame.samples != null) {
//                    ShortBuffer channelSamples = (ShortBuffer) capturedFrame.samples[0];
//                    channelSamples.rewind();
//                    ByteBuffer outBuffer = ByteBuffer.allocate(channelSamples.capacity() * 2);
//                    for (int i = 0; i < channelSamples.capacity(); i++) {
//                        outBuffer.putShort(channelSamples.get(i));
//                    }
//                    output.put(capturedFrame.timestamp, outBuffer.array());
//                }
//        }
//        grabber.stop();
//        grabber.release();
//        grabber.close();
//        LogWorker.out(LogLevel.INFO, LogType.MUSIC_PLAYER, getClass(), "Audio hashing complete.");
//        if (output.isEmpty()) return null;
//        else return output;
//    }
//
//    public AudioInfo getAudioInfo() {
//        return audioInfo;
//    }
}
