package Apps.AppAAMain.ModsShowing;

import Apps.AppAAMain.Components;
import Apps.CustomUINodes.CustomUI.ContextMenus.EasyContextMenu;
import Apps.CustomUINodes.CustomUI.Design.RowDesigner;
import Apps.CustomUINodes.CustomUI.TableViewUtils.StylizedTableRow;
import Apps.CustomUINodes.Patterns.Styles;
import LogicAndObjects.Folders.CustomFolder;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsType;
import Utility.OpenWebPage;
import LogicAndObjects.Objects.Songs.SongLogic.SongsInformation.DivaFind;
import Utility.MyUtilities;
import Apps.AppSettings.ProgramStatus;
import javafx.scene.control.MenuItem;
import javafx.scene.input.*;
import javafx.scene.layout.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;

public class TableModsRow extends StylizedTableRow<Mods> {
    private static final DataFormat SERIALIZED_MIME_TYPE = new DataFormat("application/x-java-serialized-object");

    public TableModsRow() {

        this.addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
            if ((keyEvent.getCode() == KeyCode.COPY) || (keyEvent.isControlDown() & keyEvent.getCode() == KeyCode.C)) {
                MyUtilities.setClipboard(getItem().toString());
            }
        });

        this.addEventFilter(MouseEvent.MOUSE_PRESSED, mouseE -> {
            if (!ProgramStatus.SONG_UPDATED.get()) {
                mouseE.consume();
                return;
            }
            if (!super.isEmpty()) {
                super.requestFocus();
                if (mouseE.getPickResult().getIntersectedNode() instanceof StackPane) return;
                if (mouseE.isPrimaryButtonDown()) {
                    int index = getIndex();
                    ArrayList<Integer> currentSelected = new ArrayList<>(getTableView().getSelectionModel().getSelectedIndices());
                    if (currentSelected.isEmpty()) {
                        getTableView().getSelectionModel().select(index);
                        return;
                    }
                    if (mouseE.isShiftDown()) {
                        int min = Collections.min(currentSelected);
                        getTableView().getSelectionModel().clearSelection();
                        getTableView().getSelectionModel().selectRange(min, index);
                        return;
                    }
                    if (mouseE.isControlDown()) {
                        if (!currentSelected.contains(index)) {
                            getTableView().getSelectionModel().clearSelection(index);
                        } else {
                            getTableView().getSelectionModel().select(index);
                        }
                        return;
                    }
                    getTableView().getSelectionModel().clearSelection();
                    getTableView().getSelectionModel().select(index);
                    return;
                }
            }
            if (mouseE.isSecondaryButtonDown()) {
                super.getContextMenu().show(super.getTableView(), mouseE.getScreenX(), mouseE.getScreenY());
                mouseE.consume();
            }
        });

        setOnDragDetected(e -> {
            if (!ProgramStatus.SONG_UPDATED.get()) return;
            if (!ModsTableView.getCurrentSorting().startsWith("Priority")) return;
            if (!isEmpty()) {
                Integer index = getIndex();
                Dragboard db = startDragAndDrop(TransferMode.MOVE);
                db.setDragView(snapshot(null, null));
                ClipboardContent cc = new ClipboardContent();
                cc.put(SERIALIZED_MIME_TYPE, index);
                db.setContent(cc);
                e.consume();
            }
        });
        setOnDragOver(e -> {
            if (!ProgramStatus.SONG_UPDATED.get()) return;
            if (!ModsTableView.getCurrentSorting().startsWith("Priority")) return;
            Dragboard db = e.getDragboard();
            if (db.hasContent(SERIALIZED_MIME_TYPE)) {
                if (getIndex() != (Integer) db.getContent(SERIALIZED_MIME_TYPE)) {
                    e.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                    e.consume();
                }
            }
        });
        setOnDragDropped(e -> {
            if (!ProgramStatus.SONG_UPDATED.get()) return;
            if (!ModsTableView.getCurrentSorting().startsWith("Priority")) return;
            Dragboard db = e.getDragboard();
            if (db.hasContent(SERIALIZED_MIME_TYPE)) {
                int draggedIndex = (Integer) db.getContent(SERIALIZED_MIME_TYPE);
                Mods draggedMod = getTableView().getItems().remove(draggedIndex);
                int dropIndex = isEmpty() ? getTableView().getItems().size() : getIndex();
                getTableView().getItems().add(dropIndex, draggedMod);
                e.setDropCompleted(true);
                getTableView().getSelectionModel().clearSelection();
                getTableView().getSelectionModel().select(dropIndex);
                e.consume();
                ((ModsTableView) getTableView()).updateLoadOrder();
            }
        });

        initContextMenu();
    }

    public void initContextMenu() {
        // TODO
        EasyContextMenu menu = new EasyContextMenu();
        menu.add(new MenuItem("Open in Explorer"), actionEvent -> {
            try {
                new CustomFolder(getItem().getTargetDir()).open();
            } catch (Exception ignored) {
            }
        });
        menu.add(new MenuItem("Open in Browser"), actionEvent -> {
            Mods mod = getItem();
            if (mod == null) return;
            if (mod.getJson() != null && mod.getJson().getHomepage() != null) {
                try {
                    OpenWebPage.openWebpage(new URL(mod.getJson().getHomepage()));
                } catch (Exception e) {
                    LogWorker.out(LogLevel.CRITICAL, LogType.MODS, getClass(), "Can't open webpage.", e);
                }
            } else {
                LogWorker.out(LogLevel.WARNING, LogType.MODS, getClass(), "Mod hasn't webpage in mod.json");
            }
        });
        menu.add((new MenuItem("Go to songs")), actionEvent -> {
            if (!getItem().getTypes().contains(ModsType.SONG)) {
                LogWorker.out(LogLevel.INFO, LogType.MODS, getClass(), "Mod not contains songs.");
                return;
            }
            Components.topChooser.choose("Songs");
            Components.songBase.setTextFind(getItem().toString(), DivaFind.MODS);
        });
        menu.add(new MenuItem("Copy Link"), actionEvent -> {
            if (getItem() == null) return;
            Mods mod = getItem();
            if (mod.getJson() != null && mod.getJson().getHomepage() != null) {
                MyUtilities.setClipboard(mod.getJson().getHomepage());
            }
        });

        super.setContextMenu(menu);
    }

    @Override
    protected void updateItem(Mods mods, boolean b) {
        super.updateItem(mods, b);
//        setStyle(Globals.STYLE.getValue());
    }

    @Override
    public void setStyle(Styles style) {
        RowDesigner<Mods> designer = new RowDesigner<>();
        designer.setRowStyle(style, this);
    }

}
