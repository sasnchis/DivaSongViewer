package Graphics.CustomUI.ModsShowing;

import Graphics.CustomUI.TableViewUtils.*;
import CustomExceptions.LogsTypes;
import Mods.Mods;
import Mods.ModsLogic.ModsType;
import Utility.Logs;
import Resourses.App.ProgramStatus;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;

import java.util.Set;

public class ModsTableView extends StylizedTableView<Mods> {
    // 1 - CheckBox
    private static final TableColumn<Mods, Boolean> checkBoxColumn = new TableColumn<>("Enabled?");
    // 2 - Name
    private static final TableColumn<Mods, String> modsName = new TableColumn<>("Name");
    // 3 - ModType
    private static final TableColumn<Mods, Set<ModsType>> modType = new TableColumn<>("Type");
    // 4 - lastUpdated
    private static final TableColumn<Mods, Long> lastUpdate = new TableColumn<>("Last Update");
    // 5 - priority
    private static final TableColumn<Mods, Integer> priority = new TableColumn<>("Priority");
    // 6 - mod folder size kB/MB/GB
    private static final TableColumn<Mods, Long> fileSize = new TableColumn<>("Size");

    public ModsTableView() {
        this.addClipboard();
        Logs.out(LogsTypes.INFO, "Loading ModsTable...");
        this.setRowFactory(row -> new TableModsRow());
        this.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        // Init status
        checkBoxColumn.setCellFactory(cell -> new TableCheckbox<>());
        checkBoxColumn.setCellValueFactory(cellData -> cellData.getValue().booleanEnabledProperty());
        checkBoxColumn.setMinWidth(60);
        checkBoxColumn.setMaxWidth(60);
        // Init modsName
        modsName.setCellValueFactory(cellData -> cellData.getValue().stringNameProperty());
        // Init ModTypes
        modType.setCellFactory(cell -> new TableModsType());
        modType.setCellValueFactory(cellData -> cellData.getValue().modsTypeObjectProperty());
        // Init lastUpdate
        lastUpdate.setCellFactory(cell -> new TableLastUpdate());
        lastUpdate.setCellValueFactory(cellData -> cellData.getValue().lastUpdateProperty());
        lastUpdate.setMinWidth(75);
        lastUpdate.setMaxWidth(75);
        // Init priority
        priority.setCellFactory(cell -> new TableInteger<>());
        priority.setCellValueFactory(cellData -> cellData.getValue().priorityProperty());
        priority.setMinWidth(50);
        priority.setMaxWidth(50);
        // Init FileSize
        fileSize.setCellValueFactory(cellData -> cellData.getValue().fileSizeProperty());
        fileSize.setCellFactory(cell -> new TableFileSizeCell<>());
        fileSize.setMinWidth(60);
        fileSize.setMaxWidth(60);

        this.getColumns().setAll(checkBoxColumn, modsName, modType, lastUpdate, priority, fileSize);
        checkSongUpdateStatus();

        setStyle();
        for (TableColumn<Mods, ?> col : getColumns()) {
            initContextMenu(col);
            setResizePolice(col);
        }
        widthProperty().addListener((observableValue, number, t1) -> {
            resizeColumns();
        });
        // ContextMenu
        Logs.out(LogsTypes.INFO, "Loading ModsTable complete.");
    }

    private void setResizePolice(TableColumn<Mods, ?> anyCol) {
        anyCol.setResizable(false);
    }

    @Override
    public void resizeColumns() {

        double maxWidth = getMaxWidth();
        for (TableColumn col : getColumns()) {
            if (col != modsName && col != modType)
                maxWidth -= col.getWidth();
        }
        maxWidth -= 15;
        if (modsName.getTableView() != null && modType.getTableView() != null) {
            modsName.setMaxWidth(maxWidth / 2);
            modType.setMaxWidth(maxWidth / 2);
            modsName.setMinWidth(maxWidth /2);
            modType.setMinWidth(maxWidth / 2);
        } else if (modsName.getTableView() != null) {
            modsName.setMinWidth(maxWidth);
            modsName.setMaxWidth(maxWidth);
        } else {
            modType.setMaxWidth(maxWidth);
            modType.setMinWidth(maxWidth);
        }
    }


    public void checkSongUpdateStatus() {
        Thread checker = new Thread(() -> {
            canBeSorted(false);
            try {
                while (!ProgramStatus.SONG_UPDATED.get()) {
                    Thread.sleep(20);
                }
            } catch (Exception ignored) { }
            canBeSorted(true);
        });
        checker.start();
    }

    public void canBeSorted(boolean sortable) {
        for (TableColumn col : getColumns()) {
            col.setSortable(sortable);
        }
    }

}
