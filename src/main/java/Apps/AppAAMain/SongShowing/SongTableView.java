package Apps.AppAAMain.SongShowing;

import Apps.CustomUINodes.CustomUI.TableViewUtils.*;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import LogicAndObjects.Objects.Songs.Songs;
import LogicAndObjects.Objects.Songs.SongLogic.SongsInformation.SongStatus;
import Apps.AppSettings.ProgramSettings;
import javafx.scene.control.*;

import java.util.Collection;

public class SongTableView extends StylizedTableView<Songs> {
    // 1 - Song ID
    private final static TableColumn<Songs, Integer> songID_col = new TableColumn<>("ID");
    // 2 - Song name
    private final static TableColumn<Songs, String> songName_col = new TableColumn<>("Name");
    // 3 - Status
    private final static TableColumn<Songs, SongStatus> songStatus_col = new TableColumn<>("On?");
    // 4 - from Mod
    private final static TableColumn<Songs, Mods> fromMod_col = new TableColumn<>("from");
    // 5 - Diff easy
    private final static TableColumn<Songs, Double> easyDiff_col = new TableColumn<>(Difficulty_3_Level.EASY.getShortName());
    // 6 - Diff normal
    private final static TableColumn<Songs, Double> nrliff_col = new TableColumn<>(Difficulty_3_Level.NORMAL.getShortName());
    // 7 - Diff hard
    private final static TableColumn<Songs, Double> hrdDiff_col = new TableColumn<>(Difficulty_3_Level.HARD.getShortName());
    // 8 - Diff extreme
    private final static TableColumn<Songs, Double> exDiff_col = new TableColumn<>(Difficulty_3_Level.EXTREME.getShortName());
    // 9 - Diff ExEx
    private final static TableColumn<Songs, Double> exexDiff_col = new TableColumn<>(Difficulty_3_Level.EXTRA_EXTREME.getShortName());

    public SongTableView() {
        if (!ProgramSettings.SONGNAME_LANGUAGE.exists()) ProgramSettings.SONGNAME_LANGUAGE.create();
        this.addClipboard();
        // RowFactory
        this.setRowFactory(row -> new TableSongRow());
        // 1 SONG ID
        songID_col.setCellFactory(cell -> new TableInteger<>());
        songID_col.setCellValueFactory(cellData -> cellData.getValue().songIdProperty());
        songID_col.setMinWidth(35);
        songID_col.setMaxWidth(70);
        // 2 SONG NAME
        songName_col.setCellValueFactory(cellData -> cellData.getValue().songNameProperty());
        // 3 SONG STATUS
        songStatus_col.setCellFactory(cell -> new TableSongStatus());
        songStatus_col.setCellValueFactory(cellData -> cellData.getValue().songStatusProperty());
        songStatus_col.setMinWidth(35);
        songStatus_col.setMaxWidth(35);
        // 4 MOD OWNER
        fromMod_col.setCellFactory(cell -> new TableSongFrom());
        fromMod_col.setCellValueFactory(cellData -> cellData.getValue().modProperty());
        // 5 EASY DIFF
        easyDiff_col.setCellValueFactory(cellData -> cellData.getValue().easyProperty());
        initSizeForDiffs(easyDiff_col);
        // 6 NORMAL DIFF
        nrliff_col.setCellValueFactory(cellData -> cellData.getValue().normalProperty());
        initSizeForDiffs(nrliff_col);
        // 7 HARD DIFF
        hrdDiff_col.setCellValueFactory(cellData -> cellData.getValue().hardProperty());
        initSizeForDiffs(hrdDiff_col);
        // 8 EXTREME DIFF
        exDiff_col.setCellValueFactory(cellData -> cellData.getValue().extremeProperty());
        initSizeForDiffs(exDiff_col);
        // 9 EXTRA EXTREME DIFF
        exexDiff_col.setCellValueFactory(celldata -> celldata.getValue().extraExtremeProperty());
        initSizeForDiffs(exexDiff_col);
        //
        setStyle();
        getColumns().setAll(songID_col, songName_col, songStatus_col, fromMod_col, easyDiff_col, nrliff_col, hrdDiff_col, exDiff_col, exexDiff_col);

        // CONTEXT MENU
        for (TableColumn<Songs, ?> col : getColumns()) {
            initContextMenu(col);
            setResizePolice(col);
        }
        resizeColumns();
        widthProperty().addListener((observableValue, number, t1) -> {
            resizeColumns();
        });
    }

    private static void initSizeForDiffs(TableColumn<Songs, Double> anyCol) {
        anyCol.setCellFactory(cell -> new TableSongDiff());
        anyCol.setMinWidth(35);
        anyCol.setMaxWidth(35);
    }

    private void setResizePolice(TableColumn<Songs, ?> anyCol) {
        anyCol.setResizable(false);
    }

    @Override
    public void resizeColumns() {
        double maxWidth = getMaxWidth();
        for (TableColumn col : getColumns()) {
            if (col != songName_col && col != fromMod_col)
                maxWidth -= col.getWidth();
        }
        maxWidth -= 10;
        if (songName_col.getTableView() != null && fromMod_col.getTableView() != null) {
            songName_col.setMaxWidth(maxWidth * 2 / 3);
            fromMod_col.setMaxWidth(maxWidth / 3);
            songName_col.setMinWidth(maxWidth * 2 / 3);
            fromMod_col.setMinWidth(maxWidth / 3);
        } else if (songName_col.getTableView() != null) {
            songName_col.setMinWidth(maxWidth);
            songName_col.setMaxWidth(maxWidth);
        } else {
            fromMod_col.setMaxWidth(maxWidth);
            fromMod_col.setMinWidth(maxWidth);
        }
    }

    @Override
    public void load(Collection<Songs> toLoad) {
        if (toLoad == null) return;
        super.load(toLoad);
    }
}
