package Graphics.CustomUI.Base;

import Graphics.CustomUI.CustomImageViewer;
import Graphics.CustomUI.ModsShowing.CustomModsLabel;
import Graphics.CustomUI.ModsShowing.ModsTableView;
import Graphics.Patterns.*;
import CustomExceptions.LogsTypes;
import Interfaces.Resizeable;
import Interfaces.Selectable;
import Interfaces.Stylized;
import Objects.Mods.Mods;
import Objects.Mods.ModsLogic.ModsHelper;
import Utility.Logs;
import Resourses.App.Globals;
import Settings.ProgramStatus;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;

public class ModsBase extends AnchorPane implements Resizeable, Stylized, Selectable {
    private static final TextField searchMods = new TextField();
    public static final ModsTableView modsTableView = new ModsTableView();
    private static final CustomImageViewer imageViewer = new CustomImageViewer();
    private static final StylizedLabel name = new CustomModsLabel();
    private static final CustomModsLabel info = new CustomModsLabel();

    public ModsBase() {
        searchMods.setPromptText("Search mod...");
        imageViewer.setPreserveRatio(true);
        name.setBold(true);


        modsTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (!ProgramStatus.SONG_UPDATED.get()) return;
            if (oldValue == newValue) return;
            if (newValue != null) {
                setImage(newValue);
                name.setText(newValue.toString());
                info.set(newValue);

                double height = imageViewer.getImage() != null ? imageViewer.getBoundsInLocal().getHeight() : 0.0;
                height += 20;
                AnchorPane.setTopAnchor(name, height);
                AnchorPane.setTopAnchor(info, height+20);

            }
        });
        info.setWrapText(true);
        name.setAlignment(Pos.CENTER);

        select();

        searchMods.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null && !newValue.isEmpty()) {
                modsTableView.load(ModsHelper.findMods(Globals.MOD_LIST, newValue).collect(Collectors.toCollection(ArrayList::new)));
            } else {
                modsTableView.load(Globals.MOD_LIST);
            }
        });

        setStyle();
    }

    @Override
    public void select() {
        this.getChildren().setAll(modsTableView, imageViewer, searchMods, name, info);

    }

    @Override
    public void unselect() {
        this.getChildren().setAll();
        this.getChildren().clear();
    }

    @Override
    public void setSize(double width, double height) {
        height-=55;
        this.setMaxSize(width, height);
        this.setMinSize(width, height);
        name.setMinWidth(width / 3-5);
        info.setMinWidth(width / 3-5);
        name.setMaxWidth(width / 3-5);
        info.setMaxWidth(width / 3-5);
        searchMods.setMinSize(width / 5, 25);
        searchMods.setMaxSize(width / 5, 25);

        AnchorPane.setTopAnchor(modsTableView, 25.0);
        AnchorPane.setLeftAnchor(searchMods, 5.0);
        AnchorPane.setRightAnchor(imageViewer, 0.0);
        AnchorPane.setRightAnchor(name, 5.0);
        AnchorPane.setRightAnchor(info, 5.0);
    }


    private void setImage(Mods mod) {
        String path = mod.getTargetDir();
        if (path == null || path.isEmpty()) return;
        try {
            File file = new File(path + "\\preview.jpg");
            if (file.exists()) {
                Image image = new Image(file.toURI().toString());
                imageViewer.setImage(image);
                return;
            }
            file = new File(path + "\\preview.png");
            if (file.exists()) {
                Image image = new Image(file.toURI().toString());
                imageViewer.setImage(image);
                return;
            }
            if (mod.getJson() != null) {
                if (mod.getJson().getPreview() != null) {
                    Image image = new Image(mod.getJson().getPreview(), true);
                    imageViewer.setImage(image);
                    return;
                }
            }
            imageViewer.setImage(null);
        } catch (Exception e) {
            imageViewer.setImage(null);
            Logs.out(LogsTypes.WARNING, e.getMessage());
            e.printStackTrace();
        }
    }

    public String getSearchText() {
        return searchMods.getText();
    }

    public void selectMod(Mods mod) {
        modsTableView.getSelectionModel().clearSelection();
        modsTableView.getSelectionModel().select(mod);
        modsTableView.scrollTo(mod);
    }

    public Collection<? extends Mods> getSelected() {
        return modsTableView.getSelectionModel().getSelectedItems();
    }
}
