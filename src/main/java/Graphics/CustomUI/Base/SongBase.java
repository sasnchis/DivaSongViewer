package Graphics.CustomUI.Base;

import Graphics.CustomUI.SongShowing.SongTableView;
import Interfaces.Resizeable;
import Interfaces.Selectable;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import CustomExceptions.SongIdNotFound;
import Objects.PVDB.DiffList;
import Objects.Songs.SongLogic.SongLogic;
import Objects.Songs.Songs;
import Objects.Songs.SongLogic.SongsInformation.DivaFind;
import Utility.Logs;
import Resourses.App.Globals;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SongBase extends AnchorPane implements Resizeable, Stylized, Selectable  {
    private final static TextField searchSong = new TextField();
    public final static SongTableView songTableView = new SongTableView();
    private final static AnchorPane songInfo = new AnchorPane();
    private final static ComboBox<DivaFind> searchFilter = new ComboBox<>();
    private final static ComboBox<DiffList> diffFilter = new ComboBox<>();

    public SongBase() {
        searchSong.setPromptText("Search...");
        searchSong.textProperty().addListener((obs, old, newValue) -> {
            loadSongs();
        });
        // How search
        searchFilter.valueProperty().addListener( (obs, old, newValue) -> {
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
        diffFilter.valueProperty().addListener( (obs, old, newValue) -> {
            loadSongs();
        });

        setStyle();
        this.getChildren().setAll(searchSong, songTableView, songInfo, searchFilter, diffFilter);
    }
    public void loadSongs() {
        try {
            Collection<Songs> list = SongLogic.findSongs(Globals.SONG_LIST, searchFilter.getValue(), searchSong.getText());
            if (list == null) {
                songTableView.load(null);
                return;
            }
            Stream<Songs> output = list.parallelStream().filter(song -> diffFilter.getValue().filter(song));
            songTableView.load(output.collect(Collectors.toCollection(ArrayList::new)));
        } catch (SongIdNotFound e) {
            Logs.out(LogsTypes.CRASH, "Can't find song id when find songs, " + getClass());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void select() {
        this.getChildren().setAll(searchSong, songTableView, songInfo, searchFilter, diffFilter);
        loadSongs();
    }

    @Override
    public void setSize(double width, double height) {
        height-=55;
        this.setMinSize(width, height);
        this.setMaxSize(width, height);
        searchSong.setMinSize(width/5, 25.0);
        searchSong.setMaxSize(width/5, 25.0);
        searchFilter.setMinSize(150, 25.0);
        searchFilter.setMaxSize(150, 25.0);

        AnchorPane.setTopAnchor(searchFilter, 0.0);
        AnchorPane.setLeftAnchor(searchFilter, width/5 + 20);

        AnchorPane.setTopAnchor(diffFilter, 0.0);
        AnchorPane.setLeftAnchor(diffFilter, width/5 + 220);

        AnchorPane.setLeftAnchor(searchSong, 5.0);

        AnchorPane.setLeftAnchor(songTableView, 5.0);
        AnchorPane.setTopAnchor(songTableView, 25.0);

        AnchorPane.setRightAnchor(songInfo, 5.0);
        AnchorPane.setRightAnchor(songInfo, 5.0);
    }

    public Songs getSelectedSong() {
        return songTableView.getSelectionModel().getSelectedItem();
    }

    public void setTextFind(String s, DivaFind find) {
        searchSong.setText(s);
        searchFilter.setValue(find);
    }
}
