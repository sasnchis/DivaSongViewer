package Apps.AppLyric.GUI;

import Apps.AppLyric.Exceptions.LyricFileNotFound;
import Apps.AppLyric.Exceptions.TomlParserException;
import Apps.AppLyric.Objects.CustomLyric;
import Apps.AppLyric.Objects.LyricFile;
import Apps.CustomWindowApp;
import Apps.CustomUINodes.CustomUI.Design.UpdateButton;
import Apps.CustomUINodes.Patterns.Styles;
import Apps.AppLyric.Objects.LyricTextParser;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric.Lyric;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric.LyricWithTime;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVCommandType;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVScript;
import LogicAndObjects.Objects.PVScript.ScriptTime;
import LogicAndObjects.Objects.Songs.Songs;
import GlobalResourses.App.Globals;
import GlobalResourses.App.Language;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static LogicAndObjects.Objects.Mods.UsefulMods.UsefulModsList.LyricsPatch;

public class LyricApp {
    /***
     * HOW TO USE
     * HotKeys:
     * CTRL + BACKSPACE to remove current line ONLY IF all columns are empty
     * ENTER to add line after current with 100 nanosec delay, setting position in PvDb to -1
     *
     * COMPLETE CTRL+V to paste lyrics in column with divisor '\n' (next line) symbol
     *
     * TODO SAVE IN PVDB and LYRICS PATCH
     * TODO WHEN SAVE DELETE ALL -1 POSITION
     * TODO OPTIMIZER PVDB
     * TODO LOAD FROM LYRICS PATCH
     * TODO add effects (color, may be shacking)
     * TODO ADD SEPARATE LYRIC PATCH WINDOW
     *
     * How to use:
     * 1. Select song in program and run LyricApp
     * 2. Change any line what you're want (check hotkeys for enter and remove lines)
     * 3. Change the choose box to change the displayed (editable) language
     * 4. Save file
     *
     * When a line turns red, it means that the line is in conflict with another line.
     */

    // Main
    private static CustomWindowApp stage;
    private static boolean isInit = false;
    private static Songs curSong;
    private static boolean isScrollsBarsDisabled = false;

    // Base Lyric Gui
    private static Label songInfo;
    private static VBox lyricsVBox;
    private static ScrollPane lyricsPane;
    private static ComboBox<LyricColumnEnum> selectedFirstColumn;
    private static ComboBox<LyricColumnEnum> selectedSecondColumn;
    private static UpdateButton updateButton;

    // Additional LyricsPatch GUI
    private static ToggleButton lyricsPatchOpenButton = new ToggleButton(">");
    private static ComboBox<String> selectLyricPatchTargetFile;
    private static VBox lyricsPatchVBox;
    private static ScrollPane lyricsPatchPane;
    protected static ArrayList<LyricsBox> lyricsPatchBoxes;
    private static Label lyricPatchFileSelectedInfo;

    private static ArrayList<File> pathsToLyricsFolders = new ArrayList<>();

    private static final double LYRIC_PATCH_ADDING_WIDTH = 400.0;

    protected static final ArrayList<LyricsBox> lyricBoxes = new ArrayList<>() {
        @Override
        public boolean add(LyricsBox lyricsBox) {
            super.add(lyricsBox);
            sortBoxesByTime(lyricBoxes);
            return true;
        }
    };

    public static void showGUI() {
        init();
        stage.show();
    }

    public static void closeGUI() {
        stage.close();
    }

    private static void init() {
        if (stage != null) return;
        // Checking patch
        LyricsPatch.check();
        // STAGE INIT
        double width = 600;
        if (lyricsPatchOpenButton.isSelected()) width += LYRIC_PATCH_ADDING_WIDTH;
        double height = 800;

        stage = new CustomWindowApp();
        stage.setStageStyle(false, "SongViewer Settings", width, height);
        stage.getRoot().setBackground(stage.getStyleBackground(Globals.STYLE.getValue()));
        // ------------------------ TURN ON WHEN END TESTING -----------------------------
//        stage.getTop().getExitButton().bindCloseStage(stage);
        stage.getTop().setTitle("Lyric Tool", true);
        stage.addResizeOption();
        stage.addAfterResizeAction(() -> {
            setSize(stage.getWidth(), stage.getHeight());
            setGeometry();
        });

        // Init elements
        songInfo = new Label();
        lyricsVBox = new VBox();
        lyricsPane = new ScrollPane(lyricsVBox);
        selectedFirstColumn = new ComboBox<>();
        selectedSecondColumn = new ComboBox<>();

        // CHOOSE BOXES
        selectedFirstColumn.setItems(FXCollections.observableArrayList(LyricColumnEnum.values()));
        selectedSecondColumn.setItems(FXCollections.observableArrayList(LyricColumnEnum.values()));
        selectedFirstColumn.setValue(LyricColumnEnum.Japanese);
        selectedSecondColumn.setValue(LyricColumnEnum.English);

        // LISTENER FOR BOXES
        selectedFirstColumn.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldValue, newValue) -> {
                    if (newValue != selectedSecondColumn.getValue())
                        updateAll();
                    else
                        selectedFirstColumn.setValue(oldValue);
                });
        selectedSecondColumn.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldValue, newValue) -> {
                    if (newValue != selectedFirstColumn.getValue())
                        updateAll();
                    else
                        selectedSecondColumn.setValue(oldValue);
                });

        // LYRICS LIST
        lyricsVBox.setSpacing(1);
        lyricsPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        lyricsPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        // Update Icon
        updateButton = new UpdateButton(30, 30);

        // AFTER INIT
        stage.getRoot().getChildren().addAll(songInfo, lyricsPane, selectedFirstColumn, selectedSecondColumn, updateButton);
        LyricTooltips.init();

        // Lyrics Patch After init
        if (LyricsPatch.hasMod()) {
            stage.getRoot().getChildren().add(lyricsPatchOpenButton);
            lyricsPatchOpenButton.setOnAction(e -> {
                if (lyricsPatchOpenButton.isSelected()) {
                    lyricsPatchOpenButton.setText("<");
                    addLyricPatchUI();

                    double widthToSet = Math.min(stage.getWidth() + LYRIC_PATCH_ADDING_WIDTH, stage.SCREEN_BOUNDS.getWidth());
                    stage.getScene().getWindow().setWidth(widthToSet);
                    setSize(widthToSet, stage.getHeight());
                    setGeometry();
                } else {
                    lyricsPatchOpenButton.setText(">");
                    removeLyricPatchUI();

                    double widthToSet = stage.getWidth() - LYRIC_PATCH_ADDING_WIDTH;
                    stage.getScene().getWindow().setWidth(widthToSet);
                    setSize(widthToSet, stage.getHeight());
                    setGeometry();
                }
            });
        }

        updateButton.setOnAction(e -> {
            updateAll();
            LyricsPatch.check();
        });


        isInit = true;
    }

    public static void addLyricPatchUI() {
        if (lyricsPatchPane == null) {
            selectLyricPatchTargetFile = new ComboBox<>();
            selectLyricPatchTargetFile.getSelectionModel().selectedItemProperty()
                    .addListener((obs, oldValue, newValue) -> {
                        updateLyricsPatch();
                    });
            lyricsPatchVBox = new VBox();
            lyricsPatchPane = new ScrollPane(lyricsPatchVBox);
            lyricsPatchBoxes = new ArrayList<>() {
                @Override
                public boolean add(LyricsBox lyricsBox) {
                    super.add(lyricsBox);
                    sortBoxesByTime(lyricsPatchBoxes);
                    return true;
                }
            };
            lyricPatchFileSelectedInfo = new Label();

            loadLyricPatchFiles();
            if (!selectLyricPatchTargetFile.getItems().isEmpty()) {
                lyricPatchFileSelectedInfo.setText("Select file with ComboBox.");
            } else {
                lyricPatchFileSelectedInfo.setText("No files to select");
            }
        }

        stage.getRoot().getChildren().addAll(lyricsPatchPane, selectLyricPatchTargetFile, lyricPatchFileSelectedInfo);
    }

    public static void removeLyricPatchUI() {
        stage.getRoot().getChildren().remove(lyricsPatchPane);
        stage.getRoot().getChildren().remove(selectLyricPatchTargetFile);
        stage.getRoot().getChildren().remove(lyricPatchFileSelectedInfo);
    }

    public static void loadSong(Songs song) {
        curSong = song;

        songInfo.setText("Lyrics for " + curSong.toString() + " from " + curSong.getMod().toString());
        LogWorker.out(LogLevel.INFO, LogType.LYRIC, LyricApp.class, "Load song " + songInfo.getText());
        updateAll();
    }

    public static void loadLyricPatchFiles() {
        if (curSong == null) return;
        if (selectLyricPatchTargetFile == null) return;
        try {
            ArrayList<String> files = getLyricsFiles()
                    .stream()
                    .map(f -> f.getPath())
                    .collect(Collectors.toCollection(ArrayList::new));
            selectLyricPatchTargetFile.setItems(FXCollections.observableArrayList(files));
        } catch (LyricFileNotFound e) {
            LogWorker.out(LogLevel.INFO, LogType.LYRIC, LyricApp.class, "No files found.");
        }
    }

    public static void updateAll() {
        isScrollsBarsDisabled = false;
        updateLyrics(curSong);
        updateGUI();
        updateLyricsPatch();
        updatePaths();
        loadLyricPatchFiles();
        new Thread(() -> {
            try {
                while (!isScrollsBarsDisabled) {
                    Platform.runLater(() -> lyricBoxes.forEach(LyricsBox::setScrollsPolicy));
                    Thread.sleep(500);
                }
            } catch (Exception ignored) {
            }
            isScrollsBarsDisabled = true;
        }).start();
    }

    public static void updatePaths() {
        for (Mods mod : Globals.MOD_LIST) {
            File modFolder = new File(mod.getTargetDir());
            if (modFolder.exists() && modFolder.listFiles() != null) {
                for (File file : modFolder.listFiles()) {
                    if (file.isDirectory() && file.getName().toLowerCase().contains("lyric"))
                        pathsToLyricsFolders.add(file);
                }
            }
        }
    }

    public static List<File> getLyricsFiles() throws LyricFileNotFound {
        if (curSong == null) throw new LyricFileNotFound();
        String songId = curSong.getId() + "";
        List<File> output = new ArrayList<>();
        pathsToLyricsFolders.parallelStream().forEach(file -> {
            if (file.listFiles() == null) return;
            for (File lyricFile : file.listFiles()) {
                if (lyricFile.getName().toLowerCase().startsWith(songId))
                    output.add(lyricFile);
            }
        });
        System.out.println(output);
//            return Arrays.stream(targetDir.listFiles())
//                    .parallel()
//                    .filter(file -> file.getName().startsWith(song.getId() + ""))
//                    .collect(Collectors.toList());
        if (output.isEmpty())
            throw new LyricFileNotFound();
        else return output;
    }

    public static void updateLyricsPatch() {
        if (curSong == null || selectLyricPatchTargetFile == null) return;
        if (selectLyricPatchTargetFile.getSelectionModel().getSelectedItem() == null) return;
        Songs song = curSong;
        String targetPath = selectLyricPatchTargetFile.getSelectionModel().getSelectedItem();
        try {
            LyricFile file = new LyricFile(targetPath);
            ArrayList<CustomLyric> customLyrics = new ArrayList<>(file.getLyrics());
            if (file.getTimeOffset() != null)
                customLyrics.forEach(cl -> cl.setTime(cl.getTime()
                        .plusHours(file.getTimeOffset().getHour())
                        .plusMinutes(file.getTimeOffset().getMinute())
                        .plusSeconds(file.getTimeOffset().getSecond())
                        .plusNanos(file.getTimeOffset().getNano())));
            lyricsPatchVBox.getChildren().clear();
            lyricsPatchBoxes.clear();
            for (int i = 0; i < customLyrics.size(); i++) {
                CustomLyric cl = customLyrics.get(i);
                System.out.println(cl);
                LyricsBox box = new LyricsBox(i, i, new ScriptTime(cl.getTime()), cl.getText(), null);
                lyricsPatchBoxes.add(box);
            }
            lyricsPatchVBox.getChildren().addAll(lyricsPatchBoxes);
        } catch (TomlParserException e) {
            LogWorker.out(LogLevel.WARNING, LogType.LYRIC, LyricApp.class, "Can't find lyrics array in file " + targetPath, e);
        } catch (IOException e) {
            LogWorker.out(LogLevel.WARNING, LogType.LYRIC, LyricApp.class, "Can't read/write file " + targetPath, e);
        }
    }

    public static void updateGUI() {
        if (stage == null) init();
        if (curSong == null) return;
//        LogWorker.out(LogLevel.INFO, LogType.Lyric, LyricApp.class, "Update GUI with 1st: " + selectedFirstColumn.getValue() + ", 2nd: " + selectedSecondColumn.getValue());
        lyricsVBox.getChildren().setAll(lyricBoxes);
        setSize(stage.getWidth(), stage.getHeight());
        setGeometry();
        setStyle();
    }

    protected static void updateLyrics(Songs song) {
        isScrollsBarsDisabled = false;
        LogWorker.out(LogLevel.INFO, LogType.LYRIC, LyricApp.class, "Update lyrics with 1st: " + selectedFirstColumn.getValue() + ", 2nd: " + selectedSecondColumn.getValue());
        lyricBoxes.clear();
        Lyric lyrics = new Lyric(song);
        ArrayList<LyricWithTime> lyricWithTime = new ArrayList<>();
        try {
            ArrayList<PVScript> scripts = new ArrayList<>(song.getScripts().values());
            PVScript lastScript = scripts.get(scripts.size() - 1);
            lastScript.parse();
            for (int i = 0; i < lastScript.getPvCommands().size(); i++) {
                if (lastScript.getPvCommands().get(i).Type == PVCommandType.Lyric) {
                    int orderNum = (int) lastScript.getPvCommands().get(i).param[0];
                    int decrement = 0;
                    while (lastScript.getPvCommands().get(i - (++decrement)).Type != PVCommandType.Time) ;
                    long time = lastScript.getPvCommands().get(i - decrement).param[0];
                    lyricWithTime.add(new LyricWithTime(orderNum, time));
                }
            }

        } catch (Exception e) {
            LogWorker.out(LogLevel.WARNING, LogType.SONG, LyricApp.class, "Can't get lyric timings from script.", e);
        }
        if (lyrics.getUnits() != null && lyrics.getUnits().size() > 1) {
            ArrayList<String> lyricFirstList = getLyricListBySelection(selectedFirstColumn.getValue(), lyrics);
            ArrayList<String> lyricSecondList = getLyricListBySelection(selectedSecondColumn.getValue(), lyrics);
            for (int i = 0; i < lyricWithTime.size(); i++) {
                int order = lyricWithTime.get(i).getOrderNum();
                long time = lyricWithTime.get(i).getTime();
                String lyricFirst = "";
                String lyricSecond = "";
                if (order > 0) {
                    try {
                        lyricFirst = lyricFirstList.get(order - 1);
                    } catch (Exception e) {
                        LogWorker.out(LogLevel.WARNING, LogType.LYRIC, LyricApp.class, "Can't find lyric with " + order);
                    }
                    try {
                        lyricSecond = lyricSecondList.get(order - 1);
                    } catch (Exception e) {
                        LogWorker.out(LogLevel.WARNING, LogType.LYRIC, LyricApp.class, "Can't find lyric with " + order);
                    }
                }
                lyricBoxes.add(new LyricsBox(i, order,
                        new ScriptTime(time),
                        lyricFirst,
                        lyricSecond
                ));
            }

        }
        if (lyricBoxes.isEmpty()) {
            LyricsBox lb = new LyricsBox(0, 0, new ScriptTime(1), "EMPTY FILE", "EMPTY FILE");
            lb.setDisable(true);
            lyricBoxes.add(lb);
        }
    }

    public static void setSize(double width, double height) {
        stage.setSize(width, height);
        if (LyricsPatch.hasMod()) width -= 37.5;
        if (lyricsPatchOpenButton.isSelected()) width = width * 2 / 3;
        width -= 8;

        lyricsPane.setMinSize(width, height - 72);
        lyricsPane.setMaxSize(width, height - 72);

        for (LyricsBox lyric : lyricBoxes)
            lyric.setSize(width, 25);

        selectedFirstColumn.setMinSize(100, 25);
        selectedFirstColumn.setMaxSize(100, 25);

        selectedSecondColumn.setMinSize(100, 25);
        selectedSecondColumn.setMaxSize(100, 25);

        if (lyricsPatchOpenButton.isSelected()) {
            lyricsPatchPane.setMinSize(width / 2, height - 72);
            lyricsPatchPane.setMaxSize(width / 2, height - 72);
            for (LyricsBox lyric : lyricsPatchBoxes)
                lyric.setSize(width, 25);

            selectLyricPatchTargetFile.setMinSize(80, 25);
            selectLyricPatchTargetFile.setMaxSize(80, 25);
        }
    }

    private static void setGeometry() {
        double width = stage.getWidth();
        double height = stage.getHeight();
        if (LyricsPatch.hasMod()) {
            AnchorPane.setRightAnchor(lyricsPatchOpenButton, 5.0);
            AnchorPane.setBottomAnchor(lyricsPatchOpenButton, height / 2);
        }
        AnchorPane.setLeftAnchor(lyricsPane, 4.0);
        AnchorPane.setLeftAnchor(selectedFirstColumn, 140.0);
        AnchorPane.setTopAnchor(selectedFirstColumn, 40.0);
        AnchorPane.setTopAnchor(songInfo, 20.0);
        AnchorPane.setRightAnchor(updateButton, 5.0);
        AnchorPane.setTopAnchor(updateButton, 40.0);
        AnchorPane.setTopAnchor(lyricsPane, 70.0);

        if (!lyricBoxes.isEmpty()) {
            AnchorPane.setLeftAnchor(selectedSecondColumn, 70 + lyricBoxes.get(0).getMinWidth() / 2);
            AnchorPane.setTopAnchor(selectedSecondColumn, 40.0);
        }

        if (lyricsPatchOpenButton.isSelected()) {
            if (!lyricBoxes.isEmpty()) {
                AnchorPane.setLeftAnchor(lyricsPatchPane, 10 + lyricBoxes.get(0).getMinWidth());
                AnchorPane.setTopAnchor(lyricsPatchPane, 70.0);

                AnchorPane.setLeftAnchor(selectLyricPatchTargetFile, 10 + lyricBoxes.get(0).getMinWidth());
                AnchorPane.setTopAnchor(selectLyricPatchTargetFile, 40.0);
            }
        }
    }

    private static void setStyle(Styles style) {
        String className = LyricApp.class.getSimpleName().toLowerCase();
        try {
            String css = LyricApp.class.getResource("/assets/css/" + className + "_" + style.getName() + ".css").toExternalForm();
            set(css);
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.GENERAL, LyricApp.class,
                    "Can't find theme: " + "/assets/css/" + className + "_" + style.getName() + ".css");
        }
    }

    private static void set(String pathToCss) {
        stage.getRoot().setId("root");
        stage.getRoot().getStylesheets().clear();
        stage.getRoot().getStylesheets().setAll(pathToCss);
    }

    private static void setStyle() {
        Globals.STYLE.addListener((obs, old, newValue) -> setStyle(newValue));
        setStyle(Globals.STYLE.getValue());
    }


    protected static void sortBoxesByTime(ArrayList<LyricsBox> boxes) {
        boxes.sort(Comparator.comparingLong(sct -> sct.getScriptTime().getNano()));
        LyricApp.updateGUI();
        for (int i = 0; i < boxes.size(); i++)
            boxes.get(i).setPositionInArray(i);
    }

    protected static void addLine(int after) {
        int positionInArray = after + 1;
        int pos = -1;
        lyricBoxes.add(new LyricsBox(positionInArray, pos,
                lyricBoxes.get(after).getScriptTime().addNanosec(100),
                "", ""
        ));
        updateGUI();
    }

    protected static void removeLine(int pos) {
        LyricsBox box = lyricBoxes.get(pos);
        System.out.println(box);
        if (box.getFirstText().equals("") && box.getSecondText().equals(""))
            lyricBoxes.remove(box);
        updateGUI();
    }

    protected static void fillColumn(int pos, byte col, String str) {
        ArrayList<String> toSet = new ArrayList<>(LyricTextParser.parseTextToList(str));
        System.out.println("pos = " + pos + " col = " + col + " string = " + str);
        for (int i = 0; i < toSet.size(); i++) {
            if (col == 1)
                lyricBoxes.get(pos + i).setFirstText(toSet.get(i));
            else if (col == 2)
                lyricBoxes.get(pos + i).setSecondText(toSet.get(i));
        }
        updateGUI();
    }

    private static ArrayList<String> getLyricListBySelection(LyricColumnEnum col, Lyric lyrics) {
        if (col == null) {
            LogWorker.out(LogLevel.CRASH, LogType.GENERAL, LyricApp.class, "Don't have default value.");
            throw new RuntimeException();
        }
        switch (col) {
            case Chinese:
                return loadCN(lyrics);
            case English:
                return loadEN(lyrics);
            case Romadzi:
                return loadRomadzi(lyrics);
            case Japanese:
                return loadJP(lyrics);
            default:
                LogWorker.out(LogLevel.CRASH, LogType.GENERAL, LyricApp.class, "Don't have default value.");
                throw new RuntimeException();
        }
    }

    protected static void checkCorrectPositionAll() {
        lyricBoxes.parallelStream().forEach(box -> {
            if (LyricApp.checkCorrectPosition(box)) {
                box.setId("correct_line");
                Tooltip.uninstall(box, LyricTooltips.errorPositionTooltip);
            } else {
                box.setId("incorrect_line");
                Tooltip.install(box, LyricTooltips.errorPositionTooltip);
            }
        });

    }

    protected static boolean checkCorrectPosition(LyricsBox box1) {
        if (box1.getPos() <= 0) return true;
        for (LyricsBox box2 : lyricBoxes)
            if ((box1 != box2) && (box1.getPos() == box2.getPos()))
                if (!(box1.getFirstText().equals(box2.getFirstText()) && box1.getSecondText().equals(box2.getSecondText())))
                    return false;
        return true;
    }

    protected static void checkCorrectTimeAll() {
        lyricBoxes.parallelStream().forEach(box -> {
            if (LyricApp.checkCorrectTime(box)) {
                box.setId("correct_line");
                Tooltip.uninstall(box, LyricTooltips.errorTimeTooltip);
            } else {
                box.setId("incorrect_line");
                Tooltip.install(box, LyricTooltips.errorTimeTooltip);
            }
        });
    }

    protected static boolean checkCorrectTime(LyricsBox box1) {
        if (box1.getScriptTime().getNano() <= 10000) return false; // 10 ms minimum
        for (LyricsBox box2 : lyricBoxes)
            if ((box1 != box2) && (box1.getScriptTime().getNano() == box2.getScriptTime().getNano()))
                return false;
        return true;
    }

    private static ArrayList<String> loadJP(Lyric lyrics) {
        return lyrics.getUnits().stream().filter(unit -> unit.getBase().contains(".lyric."))
                .map(PvDbUnit::getText)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private static ArrayList<String> loadEN(Lyric lyrics) {
        return lyrics.getUnitsByLang(Language.English).stream().map(PvDbUnit::getText)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private static ArrayList<String> loadCN(Lyric lyrics) {
        return lyrics.getUnitsByLang(Language.China).stream().map(PvDbUnit::getText)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private static ArrayList<String> loadRomadzi(Lyric lyrics) {
        return lyrics.getUnitsByLang(Language.Romadzi).stream().map(PvDbUnit::getText)
                .collect(Collectors.toCollection(ArrayList::new));
    }


    public static void setTesting() {
        try {
            while (!isInit)
                Thread.sleep(100);
        } catch (Exception ignored) {
        }
        stage.getTop().getExitButton().bindExitProgram();
    }
}
