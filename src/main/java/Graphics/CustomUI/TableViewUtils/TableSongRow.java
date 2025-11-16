package Graphics.CustomUI.TableViewUtils;

import ProcessWork.DivaSongProcess;
import Graphics.Apps.Main.Components;
import Graphics.CustomUI.ContextMenus.EasyContextMenu;
import CustomExceptions.LogsTypes;
import Folders.BaseFile;
import Folders.CustomFolder;
import Objects.Mods.Mods;
import Utility.MyUtilities;
import Utility.OpenWebPage;
import Objects.PVDB.PVDB;
import Objects.PVDB.PvDbTypes.PvDb_2_Type;
import Objects.Songs.SongLogic.SongLogic;
import Objects.Songs.Songs;
import Objects.Songs.SongLogic.SongsInformation.SongStatus;
import Utility.Logs;
import Utility.ReadersAndWriters.TxtWriter;
import Settings.ProgramStatus;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseEvent;

import java.io.File;
import java.net.URL;

public class TableSongRow extends StylizedTableRow<Songs> {

    public TableSongRow() {
        this.addEventFilter(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            if (!ProgramStatus.SONG_UPDATED.get()) {
                mouseEvent.consume();
                return;
            }
            if (!super.isEmpty()) {
                super.requestFocus();
                if (mouseEvent.isPrimaryButtonDown() || mouseEvent.isSecondaryButtonDown()) {
                    int index = super.getIndex();
                    if (super.getTableView().getSelectionModel().getSelectedIndices().contains(index) && mouseEvent.isPrimaryButtonDown()) {
                        super.getTableView().getSelectionModel().clearSelection(index);
                    } else {
                        super.getTableView().getSelectionModel().select(index);
                    }
                    if (mouseEvent.isSecondaryButtonDown())
                        super.getContextMenu().show(super.getTableView(), mouseEvent.getScreenX(), mouseEvent.getScreenY());
                    mouseEvent.consume();
                }
            }
        });
        initContextMenu();
    }


    public void initContextMenu() {
        EasyContextMenu menu = new EasyContextMenu();
        Menu modMenu = new Menu("Mod");
        MenuItem modCopy = new MenuItem("Copy name");
        modCopy.setOnAction(ae -> menu.copyName(getItem().getMod()));
        MenuItem modOpenExplorer = new MenuItem("Open in Explorer");
        modOpenExplorer.setOnAction(ae -> {
            try {
                new CustomFolder(getItem().getMod().getTargetDir()).open();
            } catch (Exception ignored) {
            }
        });
        MenuItem modOpenBrowser = new MenuItem("Open in Browser");
        modOpenBrowser.setOnAction(actionEvent -> {
            if (getItem() == null) return;
            Mods mod = getItem().getMod();
            if (mod.getJson() != null && mod.getJson().getHomepage() != null) {
                try {
                    OpenWebPage.openWebpage(new URL(mod.getJson().getHomepage()));
                } catch (Exception e) {
                    Logs.out(LogsTypes.CRITICAL, "Can't open webpage");
                }
            }
        });
        MenuItem copyLink = new MenuItem("Copy Link");
        copyLink.setOnAction(actionEvent -> {
            if (getItem() == null) return;
            Mods mod = getItem().getMod();
            if (mod.getJson() != null && mod.getJson().getHomepage() != null) {
                MyUtilities.setClipboard(mod.getJson().getHomepage());
            }
        });
        modMenu.getItems().addAll(modCopy, modOpenExplorer, modOpenBrowser, copyLink);
        menu.getItems().add(modMenu);
        menu.add(new MenuItem("Show song PvDb"), actionEvent -> {
            Songs song = getItem();
            TxtWriter writer = new TxtWriter("TEMP", "song_" + song);
            writer.tempFile();
            writer.writingToFile(song.getPvDbAsString());
            if (writer.isTemp()) {
                BaseFile file = new BaseFile(writer.getFile());
                try {
                    file.openFile();
                } catch (Exception openFileError) {
                    Logs.out(LogsTypes.CRITICAL, "ERROR Can't open pvdb file");
                }
            }
        });
        menu.add(new MenuItem("Show mod PvDb (full)"), actionEvent -> {
            Songs song = getItem();
            String path = song.getMod().getTargetDir();
            try {
                BaseFile file = new BaseFile(path + "\\rom\\mod_pv_db.txt");
                file.openFile();
                return;
            } catch (Exception ignored) {
            }
            try {
                BaseFile file = new BaseFile(path + "\\rom\\mdata_pv_db.txt");
                file.openFile();
                return;
            } catch (Exception ignored) {
            }
            Logs.out(LogsTypes.CRITICAL, "Can't open file");
        });
        menu.add(new MenuItem("Hide"), actionEvent -> {
            Songs song = getItem();
            if (song.getStatus() == SongStatus.DISABLED) {
                Logs.out(LogsTypes.INFO, "Can't change disabled song");
                return;
            }
            SongLogic songLogic = new SongLogic(song);
            songLogic.changeHide(!song.isHided());
            Logs.out(LogsTypes.INFO, getClass() + " " + song.getStatus().toString());
            Components.songBase.loadSongs();
        });
        menu.add(new MenuItem("Listen"), actionEvent -> {
            Songs song = getItem();
            try {
                PVDB pvdb = song.getPvDb();
                String pathToMusicFile = pvdb.getPvDbFile().getParent();
                Logs.out(LogsTypes.INFO, "Try to play " + pathToMusicFile);
                pathToMusicFile = new File(pathToMusicFile).getParent();
                pathToMusicFile += "\\" + pvdb.getPvDb(PvDb_2_Type.song_file_name).getText().replace("/", "\\");
                pathToMusicFile = pathToMusicFile.replace("#hide#", "");
                BaseFile file = new BaseFile(pathToMusicFile);
                file.openFile();
            } catch (Exception e) {
                Logs.out(LogsTypes.CRITICAL, "Can't play media " + e.getMessage());
            }
        });
//        menu.add(new MenuItem("Test"), actionEvent -> {
//            try {
//                Songs song = getItem();
//                PVDB pvdb = song.getPvDb();
//                File pathToScript = pvdb.getPvDbFile().getParentFile().getParentFile();
//                ArrayList<PvDbUnit> scriptFiles = pvdb.getDifficulty().parallelStream().
//                        filter(unit -> unit.getBase().contains("script_file_name"))
//                        .collect(Collectors.toCollection(ArrayList::new));
//                String getting = Difficulty_3_Level.EXTREME.getPvdb();
//
//                for (PvDbUnit toFind : scriptFiles) {
//                    if (toFind.getBase().contains(getting)) {
//                        pathToScript = new File(pathToScript + "\\" + toFind.getText().replace("/", "\\"));
//                    }
//                }
//                System.out.println(pathToScript);
//                PVScript script = new PVScript(pathToScript);
//                script.parse();
//                script.getPVTimingsList().forEach(System.out::println);
//
//            } catch (Exception e) {
//                e.printStackTrace();
//                Logs.out(LogsTypes.CRITICAL, "Can't decrypt script." + e.getMessage());
//            }
//        });
        menu.add(new MenuItem("Select in Diva"),  actionEvent -> {
            Songs song = getItem();
            if (song == null) return;
            try {
                if (song.getMod().getConfig().getStatus() && !song.isHided())
                    DivaSongProcess.changeID(song.getId(), 4);
            } catch (Exception e) {
                Logs.out(LogsTypes.WARNING, "Can't select song in Diva. ");
                e.printStackTrace();
            }
        });
        super.setContextMenu(menu);
    }

    @Override
    protected void updateItem(Songs song, boolean empty) {
        super.updateItem(song, empty);
    }
}
