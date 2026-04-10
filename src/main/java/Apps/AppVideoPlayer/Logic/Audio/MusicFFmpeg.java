package Apps.AppVideoPlayer.Logic.Audio;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import com.google.gson.Gson;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class MusicFFmpeg {
    private final String filePath;

    public MusicFFmpeg(String filePath) {
        this.filePath = filePath;
    }

    public MusicFFmpeg(File file) {
        this(file.getAbsolutePath());
    }

    public File oggToMP4(File output) throws IOException, IncorrectFile {
        if (filePath == null) throw new NullPointerException("Filepath is null");
        File inputFile = new File(filePath);
        if (!inputFile.exists()) throw new FileNotFoundException("File " + inputFile + " not exists.");
        if (!inputFile.getName().endsWith(".ogg")) throw new IncorrectFile("Not OGG file");
        String[] command = {
                "ffmpeg",
                "-i", inputFile.getAbsolutePath(),
                "-c:a", "aac",
                "-b:a", "320k",
                output.getAbsolutePath()
        };

        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process ffmpegProcess = pb.start();
        String ffmpegOutput;
        try (InputStream inputStream = ffmpegProcess.getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()
        ) {
            byte[] dataBuffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(dataBuffer)) != -1) {
                buffer.write(dataBuffer, 0, bytesRead);
            }
            ffmpegOutput = buffer.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(ffmpegOutput);

        return output;
    }

    public AudioInfo getAudioInfo() throws IOException {
        String[] command = {
                "ffprobe",
                "-v", "quiet",
                "-print_format", "json",
                "-show_format",
                "-show_streams",
                filePath
        };
        Process process = new ProcessBuilder(command).start();
        Gson gson = new Gson();
        String jsonOutput;
        try (InputStream inputStream = process.getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()
        ) {
            byte[] dataBuffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(dataBuffer)) != -1) {
                buffer.write(dataBuffer, 0, bytesRead);
            }
            jsonOutput = buffer.toString(StandardCharsets.UTF_8);
        }
        return gson.fromJson(jsonOutput, AudioStreams.class).streams.get(0);
    }
}
