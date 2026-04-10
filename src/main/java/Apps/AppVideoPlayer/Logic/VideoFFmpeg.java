package Apps.AppVideoPlayer.Logic;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import Utility.MyUtilities;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class VideoFFmpeg {
    private final String videoPath;

    public VideoFFmpeg(String inputPath) throws IncorrectFile {
        this.videoPath = toUSMFile(inputPath);
    }

    public VideoFFmpeg(File inputPath) throws IncorrectFile {
        this(inputPath.getPath());
    }

    public static String toUSMFile(String path) throws IncorrectFile {
        if (path.endsWith("mp4")) return path.substring(0, path.length() - 3) + "usm";
        if (path.endsWith("usm")) return path;
        else throw new IncorrectFile("Not mp4/usm file.");
    }

    public File parseVideo() throws IOException, IncorrectFile, InterruptedException {
        String programPath = MyUtilities.getRuntimePath();
        File tempFolder = new File(programPath + "\\TEMP");
        if (!tempFolder.exists()) Files.createDirectories(tempFolder.toPath());
        File outputFolder = new File(tempFolder + "\\convertedMP4");
        if (outputFolder.exists()) {
            deleteDirectory(outputFolder);
            outputFolder.delete();
        }
        Thread.sleep(10);
        String codec = getCodec(videoPath);
        LogWorker.out(LogLevel.INFO, LogType.VIDEO_PLAYER, getClass(), "Video codec: " + codec);
        String wannaCriOutput = parseWannaCRI(outputFolder);
        System.out.println(wannaCriOutput);
        String outputFilePath = findVideoFile(outputFolder.getAbsolutePath());
        if (outputFilePath == null || codec == null) throw new RuntimeException();
        String ffmpegOutput;
        File inputFile = new File(outputFilePath);
        File outputFile = new File(outputFilePath.substring(0, outputFilePath.lastIndexOf(".")) + ".mp4");
        if (outputFile.exists()) outputFile.delete();
        if (codec.equals("h264"))
            ffmpegOutput = parse_H264(inputFile, outputFile);
        else if (codec.equals("vp9"))
            ffmpegOutput = parse_VP9(inputFile, outputFile);
        else throw new IncorrectFile("Unknown codec: " + codec);
        System.out.println(ffmpegOutput);
        outputFolder.deleteOnExit();
        inputFile.delete();
        outputFile.deleteOnExit();
        System.out.println("Output codec: " + getCodec(outputFile.getAbsolutePath()));
        return outputFile;
    }
    public static void deleteDirectory(File file) {
        for (File subfile : file.listFiles()) {
            if (subfile.isDirectory()) {
                deleteDirectory(subfile);
            }
            subfile.delete();
        }
    }

    public static void addVideoToAudio(File alreadyCreatedAudioFile, File videoFile, File outputFile) throws IOException {
        String[] command = {
                "ffmpeg",
                "-i", alreadyCreatedAudioFile.getAbsolutePath(),
                "-i", videoFile.getAbsolutePath(),
                "-c:v", "copy",
                "-c:a", "copy",
                outputFile.getAbsolutePath()
        };
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process ffmpegProcess = pb.start();
        String output;
        try (InputStream inputStream = ffmpegProcess.getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()
        ) {
            byte[] dataBuffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(dataBuffer)) != -1) {
                buffer.write(dataBuffer, 0, bytesRead);
            }
            output = buffer.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(output);
        LogWorker.out(LogLevel.INFO, LogType.FFMPEG, VideoFFmpeg.class, "Video+audio added into file: " + outputFile.getAbsolutePath());
    }

    private static String findVideoFile(String extractedFolder) {
        File folder = new File(extractedFolder);
        File[] files = folder.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    String out = findVideoFile(file.getAbsolutePath());
                    if (out != null) return out;
                }
                String name = file.getName().toLowerCase();
                if (name.endsWith(".h264") || name.endsWith(".vp9") ||
                        name.endsWith(".ivf") || name.endsWith(".h265")) {
                    return file.getAbsolutePath();
                }
            }
        }
        return null;
    }

    private String parseWannaCRI(File outputFolder) throws IOException {
        String[] command = {
                "py", "-m", "wannacri", // for 100% installed wannaCRI
                "extractusm", videoPath,
                "-o",
                outputFolder.getPath()
        };
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process ffmpegProcess = pb.start();
        try (InputStream inputStream = ffmpegProcess.getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()
        ) {
            byte[] dataBuffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(dataBuffer)) != -1) {
                buffer.write(dataBuffer, 0, bytesRead);
            }
            return buffer.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String parse_H264(File inputFile, File outputFile) throws IOException {
        String[] command = {
                "ffmpeg",
                "-i", inputFile.getAbsolutePath(),
                "-preset", "ultrafast",
                outputFile.getAbsolutePath()
        };
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process ffmpegProcess = pb.start();
        try (InputStream inputStream = ffmpegProcess.getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()
        ) {
            byte[] dataBuffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(dataBuffer)) != -1) {
                buffer.write(dataBuffer, 0, bytesRead);
            }
            return buffer.toString();
        }
    }

    private static String parse_VP9(File inputFile, File outputFile) throws IOException {
        String[] command = {
                "ffmpeg",
                "-i", inputFile.getAbsolutePath(),
                "-c:v", "libx264",
                "-preset", "ultrafast",
                "-crf", "28",
                outputFile.getAbsolutePath()
        };
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process ffmpegProcess = pb.start();
        try (InputStream inputStream = ffmpegProcess.getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()
        ) {
            byte[] dataBuffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(dataBuffer)) != -1) {
                buffer.write(dataBuffer, 0, bytesRead);
            }
            return buffer.toString();
        }
    }

    public static String getCodec(String inputFile) {
        String[] command = {
                "ffprobe",
                "-v", "error",
                "-select_streams", "v:0",
                "-show_entries", "stream=codec_name",
                "-of", "default=noprint_wrappers=1:nokey=1",
                inputFile
        };
        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.redirectErrorStream(false);
            pb.redirectError(ProcessBuilder.Redirect.DISCARD);
            Process process = pb.start();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );
            String codec = reader.readLine();
            int exitCode = process.waitFor();
            if (exitCode == 0 && codec != null) {
                codec = codec.trim().toLowerCase();
                if (codec.equals("h264") || codec.equals("vp9")) {
                    return codec;
                }
            }
            return null;
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.VIDEO_PLAYER, VideoFFmpeg.class, "Can't get video codec.", e);
            return null;
        }
    }
}
