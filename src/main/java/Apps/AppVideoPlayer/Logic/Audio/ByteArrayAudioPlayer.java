package Apps.AppVideoPlayer.Logic.Audio;

import javax.sound.sampled.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class ByteArrayAudioPlayer {
    private SourceDataLine line;
    private final byte[] audioData;
    private final AudioFormat format;
    private Thread playbackThread;
    private static AtomicBoolean isPlaying;
    private static AtomicBoolean isPaused;
    private static AtomicLong currentPosition =  new AtomicLong();
    private final long totalBytes;

    public ByteArrayAudioPlayer(byte[] audioData, AudioFormat format, AtomicBoolean isPlaying, AtomicBoolean isPaused, AtomicLong currentPosition) {
        this.audioData = audioData;
        this.format = format;
        this.totalBytes = audioData.length;
        ByteArrayAudioPlayer.isPlaying = isPlaying;
        ByteArrayAudioPlayer.isPaused = isPaused;
        ByteArrayAudioPlayer.currentPosition = currentPosition;
    }

    public void playWithByteOffset(long offsetBytes) throws LineUnavailableException {
        if (offsetBytes >= totalBytes) {
            throw new IllegalArgumentException("Offset exceeds audio data length");
        }
        DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
        line = (SourceDataLine) AudioSystem.getLine(info);
        line.open(format);
        line.start();
        currentPosition.set(offsetBytes);
        isPlaying.set(true);
        playbackThread = new Thread(() -> playbackLoop(offsetBytes));
        playbackThread.setName("AudioPlayer");
        playbackThread.setDaemon(true);
        playbackThread.start();
    }

    public void playWithTimeOffset(long offsetMillis) throws LineUnavailableException {
        long bytesPerSecond = format.getFrameSize() * (long) format.getFrameRate();
        long offsetBytes = (bytesPerSecond * offsetMillis) / 1000;
        offsetBytes = Math.min(offsetBytes, totalBytes - 1);
        playWithByteOffset(offsetBytes);
    }

    public void playWithPercentage(double percentage) throws LineUnavailableException {
        long offsetBytes = (long) (totalBytes * percentage);
        playWithByteOffset(offsetBytes);
    }

    private void playbackLoop(long startOffset) {
        try {
            int bufferSize = 4096;
            byte[] buffer = new byte[bufferSize];
            long position = startOffset;
            while (isPlaying.get() && position < totalBytes) {
                if (isPaused.get()) {
                    Thread.sleep(10);
                    continue;
                }
                int bytesToRead = (int) Math.min(bufferSize, totalBytes - position);
                System.arraycopy(audioData, (int) position, buffer, 0, bytesToRead);
                int bytesWritten = line.write(buffer, 0, bytesToRead);
                position += bytesWritten;
                currentPosition.set(position);
                Thread.sleep(1);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public long getCurrentPositionMillis() {
        long bytesPerSecond = format.getFrameSize() * (long) format.getFrameRate();
        return (currentPosition.get() * 1000) / bytesPerSecond;
    }

    public long getCurrentPositionMicros() {
        long bytesPerSecond = format.getFrameSize() * (long) format.getFrameRate();
        return (currentPosition.get() * 1000000) / bytesPerSecond;
    }

    public long getTotalDurationMillis() {
        long bytesPerSecond = format.getFrameSize() * (long) format.getFrameRate();
        return (totalBytes * 1000) / bytesPerSecond;
    }

    public long getTotalDurationMicros() {
        long bytesPerSecond = format.getFrameSize() * (long) format.getFrameRate();
        return (totalBytes * 1000000) / bytesPerSecond;
    }

    public void stop() {
        isPlaying.set(false);
        if (playbackThread != null) {
            try {
                playbackThread.join(1000);
            } catch (InterruptedException e) {
                playbackThread.interrupt();
            }
        }
    }

    public void seekTo(long newPositionMicros) {
        if (!isPlaying.get()) {
            throw new IllegalStateException("Player is not playing");
        }
        long bytesPerSecond = format.getFrameSize() * (long) format.getFrameRate();
        long newOffsetBytes = (bytesPerSecond * newPositionMicros) / 100000;
        newOffsetBytes = Math.min(newOffsetBytes, totalBytes - 1);
        newOffsetBytes = newOffsetBytes/4;
        newOffsetBytes *= 4;
        isPlaying.set(false);
        try {
            if (playbackThread != null) {
                playbackThread.join(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        try {
            playWithByteOffset(newOffsetBytes);
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    private void cleanup() {
        if (line != null) {
            line.stop();
            line.close();
        }
    }
}