package Apps.AppAAMain.Base;

import Apps.AppAAMain.SongShowing.SongTableView;
import Apps.AppVideoPlayer.VideoPlayerGUI;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Interfaces.Resizeable;
import LogicAndObjects.Interfaces.Selectable;
import LogicAndObjects.Interfaces.Stylized;
import LogicAndObjects.CustomExceptions.SongIdNotFound;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.DiffList;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import LogicAndObjects.Objects.Songs.SongLogic.SongLogic;
import LogicAndObjects.Objects.Songs.Songs;
import LogicAndObjects.Objects.Songs.SongLogic.SongsInformation.DivaFind;
import Apps.AppSettings.ProgramStatus;
import GlobalResourses.App.Globals;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SongBase extends AnchorPane implements Resizeable, Stylized, Selectable {
    private final static TextField searchSong = new TextField();
    public final static SongTableView songTableView = new SongTableView();
    private final static AnchorPane songInfo = new AnchorPane();
    private final static ComboBox<DivaFind> searchFilter = new ComboBox<>();
    private final static ComboBox<DiffList> diffFilter = new ComboBox<>();

    public final static VideoPlayerGUI videoPlayer = new VideoPlayerGUI();

    public SongBase() {
        searchSong.setPromptText("Search...");
        searchSong.textProperty().addListener((obs, old, newValue) -> {
            loadSongs();
        });
        // How search
        searchFilter.valueProperty().addListener((obs, old, newValue) -> {
            loadSongs();
        });
        // TODO selected item
        songTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSong, curSong) -> {

        });
        ObservableList<DivaFind> listToFind = FXCollections.observableArrayList(DivaFind.values());
        searchFilter.setItems(listToFind);
        searchFilter.setValue(DivaFind.SONG_NAME);

        diffFilter.setItems(FXCollections.observableArrayList(DiffList.values()));
        diffFilter.setValue(DiffList.ALL);
        diffFilter.valueProperty().addListener((obs, old, newValue) -> {
            loadSongs();
        });


        setStyle();
        select();
    }

    public void loadSongs() {
        try {
            if (!ProgramStatus.GRAPHICS_INIT.get()) return;
            Collection<Songs> list = SongLogic.findSongs(Globals.SONG_LIST, searchFilter.getValue(), searchSong.getText());
            if (list == null) {
                songTableView.load(null);
                return;
            }
            Stream<Songs> output = list.parallelStream().filter(song -> diffFilter.getValue().filter(song));
            songTableView.load(output.collect(Collectors.toCollection(ArrayList::new)));
        } catch (SongIdNotFound e) {
            LogWorker.out(LogLevel.CRASH, LogType.SONG, this.getClass(), "Can't find song id when find songs.", e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void select() {
        this.getChildren().setAll(searchSong, songTableView, songInfo, searchFilter, diffFilter, videoPlayer);
        loadSongs();
        setSize(getMaxWidth(), getMaxHeight());
        setSize(getMaxWidth(), getMaxHeight());
    }

    @Override
    public void setSize(double width, double height) {
        height -= 55;
        this.setMinSize(width, height);
        this.setMaxSize(width, height);
        searchSong.setMinSize(width / 5, 25.0);
        searchSong.setMaxSize(width / 5, 25.0);
        searchFilter.setMinSize(150, 25.0);
        searchFilter.setMaxSize(150, 25.0);

        AnchorPane.setTopAnchor(searchFilter, 0.0);
        AnchorPane.setLeftAnchor(searchFilter, width / 5 + 20);

        AnchorPane.setTopAnchor(diffFilter, 0.0);
        AnchorPane.setLeftAnchor(diffFilter, width / 5 + 220);

        AnchorPane.setLeftAnchor(searchSong, 5.0);

        AnchorPane.setLeftAnchor(songTableView, 5.0);
        AnchorPane.setTopAnchor(songTableView, 25.0);

        AnchorPane.setRightAnchor(songInfo, 5.0);
        AnchorPane.setRightAnchor(songInfo, 5.0);

        AnchorPane.setRightAnchor(videoPlayer, 1.0);
        AnchorPane.setBottomAnchor(videoPlayer, 10.0);

//        videoPlayer.setSize();
    }

    public Songs getSelectedSong() {
        return songTableView.getSelectionModel().getSelectedItem();
    }

    public void setTextFind(String s, DivaFind find) {
        searchSong.setText(s);
        searchFilter.setValue(find);
    }

    public static void selectSearch() {
        if (ProgramStatus.GRAPHICS_INIT.get())
            searchSong.requestFocus();
    }

    public static void selectTable() {
        if (ProgramStatus.GRAPHICS_INIT.get() && ProgramStatus.SONG_UPDATED.get())
            songTableView.requestFocus();
    }
    public static void selectRowByLine(int line) {
        songTableView.getSelectionModel().select(line);
        songTableView.scrollTo(line);
    }
    public static void selectRowBySong(Songs song) {
        songTableView.getSelectionModel().select(song);
        songTableView.scrollTo(song);
    }
    public static void selectRowById(int id) {
        Songs song = Globals.SONG_LIST.getByIdFirst(id);
        if (song != null)
            selectRowBySong(song);
        else
            LogWorker.out(LogLevel.INFO, LogType.SONG, SongBase.class,"Can't find song with ID " + id);
    }
}
