package Graphics.CustomUI.TableViewUtils;

import Graphics.Apps.Main.Components;
import Graphics.CustomUI.ContextMenus.EasyContextMenu;
import Graphics.CustomUI.Design.RowDesigner;
import Graphics.Patterns.Styles;
import CustomExceptions.LogsTypes;
import Folders.CustomFolder;
import Mods.Mods;
import Mods.ModsLogic.ModsType;
import Utility.OpenWebPage;
import Songs.SongLogic.SongsInformation.DivaFind;
import Utility.Logs;
import Utility.MyUtilities;
import Resourses.App.ProgramStatus;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;

public class TableModsRow extends StylizedTableRow<Mods> {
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
                    Logs.out(LogsTypes.CRITICAL, "Can't open webpage");
                }
            }
        });
        menu.add((new MenuItem("Go to songs")), actionEvent -> {
            if (!getItem().getTypes().contains(ModsType.SONG)) {
                Logs.out(LogsTypes.INFO, "Mod not contains songs.");
                return;
            }
            Components.topChooser.choose("Songs");
            Components.songBase.setTextFind(getItem().toString(), DivaFind.MODS);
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
