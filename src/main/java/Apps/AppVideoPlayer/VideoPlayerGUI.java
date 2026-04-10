package Apps.AppVideoPlayer;

import Apps.AppVideoPlayer.Logic.Audio.AudioInfo;
import Apps.AppVideoPlayer.Logic.Audio.MusicFFmpeg;
import Apps.AppVideoPlayer.Logic.VideoFFmpeg;
import Apps.CustomUINodes.CustomUI.Design.MyBackgrounds;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.CustomExceptions.NotLoaded;
import LogicAndObjects.Interfaces.Resizeable;
import Utility.MyUtilities;
import com.sun.istack.NotNull;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.util.Duration;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import static Apps.AppAAMain.Base.SongBase.songTableView;

public class VideoPlayerGUI extends AnchorPane implements Resizeable {
    private File videoFile;
    private File audioFile;

    private Media videoData;

    private MediaPlayer videoPlayer;

    private MediaBar mediaBar;
    private MediaView mediaView;

    private boolean isInit = false;

    public VideoPlayerGUI(@NotNull String videoPath, @NotNull String musicPath)
            throws IOException, IllegalArgumentException, NullPointerException, IncorrectFile, InterruptedException {
        // Null checking
        if (videoPath == null || musicPath == null)
            throw new NullPointerException();
        if (videoPath.isEmpty() || musicPath.isEmpty())
            throw new IllegalArgumentException("Empty value not allowed.");
        setVideoFile(new File(videoPath));
        setAudioFile(new File(musicPath));

        this.setBackground(MyBackgrounds.backLightBlue);
        this.setId("VideoPlayer");
        init();
    }

    public VideoPlayerGUI() {
        this.setBackground(MyBackgrounds.backLightBlue);
        this.setId("VideoPlayer");
    }

    @Override
    public void setSize(double width, double height) {
        width = width - songTableView.getMaxWidth() - 10;
        height = width * 9 / 16;
        System.out.println(width + " " + height);
        this.setMinSize(width, height);
        this.setMaxSize(width, height);
        if (!isInit) return;
        mediaView.setFitWidth(width);
        mediaView.setFitHeight(height);
        mediaView.setPreserveRatio(false);
        mediaBar.setSize(width, height);
    }

    public void setVideoFile(File videoFile) throws FileNotFoundException, IncorrectFile {
        if (checkVideoFile(videoFile)) {
            isInit = false;
            this.videoFile = videoFile;
        }
    }

    public void setAudioFile(File audioFile) throws FileNotFoundException {
        if (checkAudioFile(audioFile)) {
            isInit = false;
            this.audioFile = audioFile;
        }
    }

    private boolean checkVideoFile(File videoFile) throws IncorrectFile, FileNotFoundException {
        if (videoFile == null)
            throw new NullPointerException();
        videoFile = new File(VideoFFmpeg.toUSMFile(videoFile.getPath()));
        if (videoFile.isDirectory())
            throw new IllegalArgumentException("Directory not allowed.");
        if (!videoFile.exists())
            throw new FileNotFoundException("Video file not found. " + videoFile);
        if (!videoFile.getName().endsWith(".usm"))
            throw new IncorrectFile("File must be usm format");
        return true;
    }

    private boolean checkAudioFile(File audioFile) throws FileNotFoundException {
        if (audioFile == null)
            throw new NullPointerException();
        if (audioFile.isDirectory())
            throw new IllegalArgumentException("Directory not allowed.");
        if (!audioFile.exists())
            throw new FileNotFoundException("Audio file not found. " + audioFile);
        return true;
    }

    public void init() throws IOException, IncorrectFile, InterruptedException {
        stop();
        this.getChildren().removeAll();
        Thread.sleep(100);
        String programPath = MyUtilities.getRuntimePath();
        File audioOnly = new File(programPath + "\\TEMP\\convertedAudio.mp4");
        if (audioOnly.exists()) audioOnly.delete();
        audioOnly.deleteOnExit();
        File audioVideo = new File(programPath + "\\TEMP\\convertedMP4.mp4");
        if (audioVideo.exists()) audioVideo.delete();
        audioVideo.deleteOnExit();
        if (checkAudioFile(audioFile)) {
            MusicFFmpeg musicFFmpeg = new MusicFFmpeg(audioFile);
            musicFFmpeg.oggToMP4(audioOnly);
        }
        if (checkVideoFile(videoFile)) {
            VideoFFmpeg videoFFmpeg = new VideoFFmpeg(videoFile);
            File videoFile = videoFFmpeg.parseVideo();
            VideoFFmpeg.addVideoToAudio(audioOnly, videoFile, audioVideo);
            Thread.sleep(1000);
            videoData = new Media(audioVideo.toURI().toString());
        }
        File convertedMP4Path = new File(programPath+"\\TEMP\\convertedMP4");
        VideoFFmpeg.deleteDirectory(convertedMP4Path);
        convertedMP4Path.delete();
        audioOnly.delete();

        if (audioVideo.exists()) {
            // Video player
            videoPlayer = new MediaPlayer(videoData);
        }
        // GUI
        mediaBar = new MediaBar();
        if (videoFile != null)
            mediaView = new MediaView(videoPlayer);
        mediaBar.initPauseButton(e -> {
            if (mediaBar.getButtonStatus()) {
                mediaBar.setButtonText(">");
            } else {
                mediaBar.setButtonText("||");
            }
            setPause(mediaBar.getButtonStatus());
        });
        mediaBar.initTimeSliderMoving((obs, oldValue, newValue) -> {
            try {
                if (isInit) {
                    videoPlayer.seek(Duration.millis((double) newValue.longValue() / 100));
                    Thread.sleep(100);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        AnchorPane.setBottomAnchor(mediaBar, 1.0);

        AudioInfo audioInfo = new MusicFFmpeg(audioVideo).getAudioInfo();
        System.out.println(audioInfo);
        mediaBar.setEndTime((long) (audioInfo.duration * 100000));
//        System.out.println("Duration: " + videoData.getDuration().toMillis());

        videoPlayer.currentTimeProperty().addListener((obs, oldVal, newVal) -> {
            if (mediaBar != null) {
                mediaBar.updateTime(newVal.toMillis() * 100);
            }
        });


        getChildren().add(mediaView);
        getChildren().add(mediaBar);
        addAutoHideBar();

        setSizeBranch(getMaxWidth(), getMaxHeight());
        isInit = true;
    }

    public void start() throws NotLoaded {
        if (!isInit) throw new NotLoaded();
        try {
            Thread.sleep(10);
            if (videoFile != null)
                videoPlayer.play();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void addAutoHideBar() {
        this.addEventHandler(MouseEvent.MOUSE_ENTERED, mouseEvent -> {
            if (!isInit) return;
            System.out.println("Test");
        });
    }

    public boolean isInit() {
        return isInit;
    }

    public boolean getIsPaused() {
        return mediaBar.getButtonStatus();
    }

    private void hideBar() {
        mediaBar.setVisible(false);
    }

    private void showBar() {
        mediaBar.setVisible(true);
    }

    public void setPause(boolean isPaused) {
        if (isPaused)
            pause();
        else
            resume();
    }

    private void pause() {
        if (!isInit) return;
        videoPlayer.pause();
    }

    private void resume() {
        if (!isInit) return;
        videoPlayer.play();
    }

    public void stop() {
        if (!isInit) return;
        videoPlayer.stop();
        videoPlayer.dispose();
        videoPlayer = null;
        videoData = null;
        mediaBar = null;
        isInit = false;
    }
}
