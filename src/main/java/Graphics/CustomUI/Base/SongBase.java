package Graphics.CustomUI.Base;

import Graphics.CustomUI.SongShowing.SongTableView;
import Interfaces.Resizeable;
import Interfaces.Selectable;
import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import CustomExceptions.SongIdNotFound;
import Songs.SongLogic.SongLogic;
import Songs.Songs;
import Songs.SongLogic.SongsInformation.DivaFind;
import Utility.Logs;
import Resourses.App.Globals;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class SongBase extends AnchorPane implements Resizeable, Stylized, Selectable  {
    private final static TextField searchSong = new TextField();
    public final static SongTableView songTableView = new SongTableView();
    private final static AnchorPane songInfo = new AnchorPane();
    private final static ComboBox<DivaFind> whereSearch = new ComboBox<>();

    public SongBase() {
        searchSong.setPromptText("Search...");
        searchSong.textProperty().addListener((obs, old, newValue) -> {
            loadSongs();
        });
        // How search
        whereSearch.valueProperty().addListener( (obs, old, newValue) -> {
            loadSongs();
        });
        // selected item
        songTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSong, curSong) -> {

        });
        ObservableList<DivaFind> listToFind = FXCollections.observableArrayList(DivaFind.values());
        whereSearch.setItems(listToFind);
        whereSearch.setValue(DivaFind.SONG_NAME);
        setStyle();
        this.getChildren().setAll(searchSong, songTableView, songInfo, whereSearch);
    }
    public void loadSongs() {
        try {
            songTableView.load(SongLogic.findSongs(Globals.SONG_LIST, whereSearch.getValue(), searchSong.getText()));
        } catch (SongIdNotFound e) {
            Logs.out(LogsTypes.CRASH, "Can't find song id when find songs, " + getClass());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void select() {
        this.getChildren().setAll(searchSong, songTableView, songInfo, whereSearch);
        loadSongs();
    }

    @Override
    public void setSize(double width, double height) {
        height-=55;
        this.setMinSize(width, height);
        this.setMaxSize(width, height);
        searchSong.setMinSize(width/5, 25.0);
        searchSong.setMaxSize(width/5, 25.0);
        whereSearch.setMinSize(150, 25.0);
        whereSearch.setMaxSize(150, 25.0);

        AnchorPane.setTopAnchor(whereSearch, 0.0);
        AnchorPane.setLeftAnchor(whereSearch, width/5 + 20);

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
        whereSearch.setValue(find);
    }
}
