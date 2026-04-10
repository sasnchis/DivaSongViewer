package Testers;

import Apps.AppVideoPlayer.Logic.Audio.AudioPlayer;
import Apps.AppVideoPlayer.Logic.VideoFFmpeg;
import Apps.CustomUINodes.CustomUI.Design.TimeSliders.TimeSliderMusicAndVideo;
import Threads.ThreadModsLoader;
import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Scene;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;

public class Tester
        extends Application {
    // Testing UI;
    AnchorPane root = new AnchorPane();
    ImageView imageView = new ImageView();
    Scene scene = new Scene(root);
    ToggleButton pauseButton = getToggleButton();
    TimeSliderMusicAndVideo timeSlider;

    static String musicFilePath = "E:\\Games\\DivaMods\\CustomSongs\\LADD233\\Absolute Queen\\test.ogg";
    static String videoFilePath = "E:\\Games\\DivaMods\\CustomSongs\\LADD233\\Absolute Queen\\test.usm";

    static AudioPlayer player;

    static double width = 1280;
    static double height = 720;

    static SimpleObjectProperty<Image> imageObs = new SimpleObjectProperty<>();


    static long lastVideoPos = 0;

    public static void main(String[] args) {
        ThreadModsLoader modsLoader = new ThreadModsLoader();
        modsLoader.run();
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Test VideoPlayer");
        root.setMinSize(width, height);

        VideoFFmpeg videoFFmpeg = new VideoFFmpeg(videoFilePath);
        File file = videoFFmpeg.parseVideo();
//        System.out.println(mediaPlayerFile);
        Media media = new Media(file.toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        MediaView mediaView = new MediaView(mediaPlayer);
        mediaPlayer.setMute(true);
        mediaView.setFitHeight(height);
        mediaView.setFitWidth(width);

        player = new AudioPlayer(musicFilePath);
        player.loadAudio();
        player.initAudioModule();
        try {
            Thread.sleep(10);
        } catch (Exception ignored) { }
        mediaPlayer.play();

        timeSlider = new TimeSliderMusicAndVideo(player.getAudioDurationMicros() / 10);
//        timeSlider.setEndTimeDirectly((long) (player.getMusicFFmpeg().getAudioInfo().duration / 10));
        timeSlider.onChange((obs, oldValue, newValue) -> {
            try {
                if (player.isPlaying()) {
                    boolean pausedEarlier = player.isPaused();
                    player.pause();
                    Thread.sleep(50);
                    player.seekTo(newValue.longValue());
                    timeSlider.setTime(newValue.longValue());
                    System.out.println(newValue.longValue());
                    mediaPlayer.seek(Duration.millis(newValue.longValue()/100));
                    Thread.sleep(50);
                    if (!pausedEarlier)
                        player.resume();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        timeSlider.setSize(width - 50, 20);
        AnchorPane.setBottomAnchor(timeSlider, 5.0);
        AnchorPane.setRightAnchor(timeSlider, 15.0);
        AnchorPane.setBottomAnchor(pauseButton, 5.0);
        AnchorPane.setLeftAnchor(pauseButton, 5.0);

        Thread thread = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(10);
                    updatePosTimeSlider();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        thread.start();

        root.getChildren().addAll(mediaView, pauseButton, timeSlider);

        imageView.setFitWidth(width);
        imageView.setFitHeight(height);

        stage.setScene(scene);
        stage.show();
        try {
//            while (!ProgramStatus.MODS_UPDATED.get())
//                Thread.sleep(100);
//            LyricApp.showGUI();
//            Mods mod = new Mods(TestingPVDB.folder);
//            Globals.MOD_LIST.add(mod);
//            CustomSongList songs = SongLoader.loadAll(List.of(mod));
//            LyricApp.loadSong(songs.getByIdFirst(2639));
//            LyricApp.setTesting();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private ToggleButton getToggleButton() {
        ToggleButton pauseButton = new ToggleButton("||");
        pauseButton.setMinSize(25, 25);
        pauseButton.setMaxSize(25, 25);
        pauseButton.setOnAction(e -> {
            try {
                if (pauseButton.isSelected()) {
                    pauseButton.setText(">");
                    player.pause();
                } else {
                    pauseButton.setText("||");
                    player.resume();
                }
            } catch (Exception er) {
                throw new RuntimeException();
            }
        });
        return pauseButton;
    }

    private void updatePosTimeSlider() {
        if (player == null || player.isPaused()) return;
        long lastPos = player.getTimeStampMicros() / 10;
        timeSlider.setTime(lastPos);
    }
}
