package Apps.AppVideoPlayer.Logic.Audio;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

import javax.sound.sampled.*;
import java.io.File;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class AudioPlayer {
    private String musicPath;
    private TreeMap<Long, byte[]> audioTimeMap = new TreeMap<>();

    private AtomicBoolean isPlaying;
    private AtomicBoolean isPaused;
    private AtomicLong currentPosition;

    private AudioFormat audioFormat;
    private ByteArrayAudioPlayer audioPlayer;

    private MusicFFmpegJavaCV musicFFmpeg;

    public AudioPlayer(String musicPath) {
        this.musicPath = musicPath;
        isPlaying = new AtomicBoolean();
        isPaused = new AtomicBoolean();
        currentPosition = new AtomicLong();
    }
    public AudioPlayer(File musicPath) {
        this(musicPath.getPath());
    }

    public MusicFFmpegJavaCV getMusicFFmpeg() {
        return musicFFmpeg;
    }

    public void unloadAudioModule() {
        stop();
        audioFormat = null;
        audioPlayer = null;
    }

    public void play() throws LineUnavailableException {
        audioPlayer.playWithTimeOffset(0);
    }

    public long getAudioDurationMicros() {
        return audioPlayer.getTotalDurationMicros();
    }

    public long getAudioDurationMillis() {
        return audioPlayer.getTotalDurationMillis();
    }

    public long getTimeStampMicros() {
        return audioPlayer.getCurrentPositionMicros();
    }
    public long getTimeStampMillis() {
        return audioPlayer.getCurrentPositionMillis();
    }
    public void seekTo(long timeStamp) {
        audioPlayer.seekTo(timeStamp);
    }

    public void initAudioModule() {
//        AudioInfo audioInfo = musicFFmpeg.getAudioInfo();
//        audioFormat = new AudioFormat(audioInfo.sampleRate, 16,
//                audioInfo.channels, true, true);
//        audioPlayer = new ByteArrayAudioPlayer(getBytesArrayAfterPosition(0), audioFormat, isPlaying, isPaused, currentPosition);
    }

    public void loadAudio() {
        try {
            audioTimeMap.clear();
//            musicFFmpeg = new MusicFFmpegJavaCV(musicPath);
//            HashMap<Long, byte[]> musicAudio = musicFFmpeg.getTimeAudioMap();
//            audioTimeMap.putAll(musicAudio);
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.MUSIC_PLAYER, getClass(), "Music not loaded. ", e);
        }
    }

    public byte[] getBytesArrayAfterPosition(long pos) {
        ArrayList<Byte> byteArrayList = new ArrayList<>();
        audioTimeMap.keySet().stream()
                .filter(time -> time > pos)
                .map(audioTimeMap::get)
                .filter(audioBytes -> audioBytes != null && audioBytes.length>0)
                .forEach(audioBytes -> {
                    for (byte b : audioBytes)
                        byteArrayList.add(b);
                });
        byte[] output = new byte[byteArrayList.size()];
        for (int i = 0; i < output.length; i++)
            output[i] = byteArrayList.get(i);
        return output;
    }

    public void pause() {
        if (isPlaying.get() && !isPaused.get()) {
            isPaused.set(true);
        }
    }

    public void resume() {
        if (isPlaying.get() && isPaused.get()) {
            isPaused.set(false);
        }
    }

    public void stop() {
        audioPlayer.stop();
    }

    public boolean isPaused() {
        return isPaused.get();
    }

    public boolean isPlaying() {
        return isPlaying.get();
    }
}
