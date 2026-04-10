package Apps.AppAAMain.SongShowing;

import Apps.AppAAMain.Components;
import Apps.AppVideoPlayer.Logic.VideoFFmpeg;
import Apps.CustomUINodes.CustomUI.ContextMenus.EasyContextMenu;
import Apps.CustomUINodes.CustomUI.TableViewUtils.StylizedTableRow;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.CustomExceptions.NotLoaded;
import LogicAndObjects.Folders.BaseFile;
import LogicAndObjects.Folders.CustomFolder;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import Utility.MyUtilities;
import Utility.OpenWebPage;
import LogicAndObjects.Objects.Songs.SongLogic.SongLogic;
import LogicAndObjects.Objects.Songs.Songs;
import LogicAndObjects.Objects.Songs.SongLogic.SongsInformation.SongStatus;
import Utility.ReadersAndWriters.TxtWriter;
import Apps.AppSettings.ProgramStatus;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseEvent;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;

import static Apps.AppAAMain.Base.SongBase.videoPlayer;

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
                    LogWorker.out(LogLevel.CRITICAL, LogType.MODS, getClass(), "Can't open webpage.", e);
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
                    LogWorker.out(LogLevel.CRITICAL, LogType.SONG, getClass(), "Can't open PvDb file.", openFileError);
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
            LogWorker.out(LogLevel.CRITICAL, LogType.SONG, getClass(), "Can't open file.");
        });
        menu.add(new MenuItem("Hide"), actionEvent -> {
            Songs song = getItem();
            if (song.getStatus() == SongStatus.DISABLED) {
                LogWorker.out(LogLevel.INFO, LogType.SONG, getClass(), "Can't change disabled song.");
                return;
            }
            SongLogic songLogic = new SongLogic(song);
            songLogic.changeHide(!song.isHided());
            LogWorker.out(LogLevel.INFO, LogType.SONG, getClass(), "Changing to " + song.getStatus().toString());
            Components.songBase.loadSongs();
        });
        menu.add(new MenuItem("Listen"), actionEvent -> { // TODO Separate music player
            Songs song = getItem();
            if (song == null) return;
            // INTERNAL PLAYER

            if (videoPlayer.isInit()) videoPlayer.stop();
            PvDbUnit movieFile = song.getPvDb().getPvDb(PvDb_2_Type.movie_file_name);
            PvDbUnit audioFile = song.getPvDb().getPvDb(PvDb_2_Type.song_file_name);

            String modPath = song.getMod().getTargetDir();
//            String moviePath = modPath+"\\"+movieFile.getText().replace("/", "\\");
//            VideoFFmpeg videoFFmpeg = new VideoFFmpeg(moviePath);
//            System.out.println(videoFFmpeg.getCodec());

            if (audioFile != null && audioFile.getText() != null) {
                try {
                    videoPlayer.setAudioFile(new File(modPath+"\\"+audioFile.getText().replace("/", "\\")));
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            if (movieFile != null && movieFile.getText() != null) {
                try {
                    videoPlayer.setVideoFile(new File(modPath+"\\"+movieFile.getText().replace("/", "\\")));
                } catch (FileNotFoundException | IncorrectFile e) {
                    System.out.println("Video file not found, " + modPath+"\\"+movieFile.getText().replace("/", "\\"));
                    e.printStackTrace();
                }
            }
            try {
                videoPlayer.init();
                videoPlayer.setSize(Components.songBase.getMaxWidth(), Components.songBase.getMaxHeight());
                videoPlayer.start();
            } catch (IOException | IncorrectFile e) {
                e.printStackTrace();
            } catch (NotLoaded e) {
                e.printStackTrace();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            // EXTERNAL PLAYER
//            try {
//                ModPvDb pvdb = song.getPvDb();
//                String pathToMusicFile = pvdb.getPvDbFile().file.getParent();
//                LogWorker.out(LogLevel.INFO, LogType.SONG, getClass(), "Try to play " + pathToMusicFile);
//                pathToMusicFile = new File(pathToMusicFile).getParent();
//                pathToMusicFile += "\\" + pvdb.getPvDb(PvDb_2_Type.song_file_name).getText().replace("/", "\\");
//                pathToMusicFile = pathToMusicFile.replace("#hide#", "");
//                BaseFile file = new BaseFile(pathToMusicFile);
//                file.openFile();
//            } catch (Exception e) {
//                LogWorker.out(LogLevel.CRITICAL, LogType.SONG, getClass(), "Can't play media " + e.getMessage());
//            }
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
            song.selectInDiva();
        });
        super.setContextMenu(menu);
    }

    @Override
    protected void updateItem(Songs song, boolean empty) {
        super.updateItem(song, empty);
    }

}
