package Apps.AppExcel.ExcelApp;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import Apps.WindowsChooser.ChooserAlternate;
import Apps.AppAAMain.Components;
import LogicAndObjects.Interfaces.Stylized;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import Apps.AppExcel.Excel.Mods.ModsExcel;
import Apps.AppExcel.Excel.Mods.ModsSheet;
import GlobalResourses.App.Globals;
import Apps.AppExcel.Excel.Songs.SongExcel;
import LogicAndObjects.Objects.Songs.SongLogic.SongLogic;
import Apps.AppExcel.Excel.Songs.SongSheet;
import LogicAndObjects.Objects.Songs.Songs;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.WindowEvent;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;

public class ExcelApp implements Stylized {
    private static Stage stage;
    private final AnchorPane root = new AnchorPane();
    private final Scene scene = new Scene(root);
    private final CheckBox modsExport = new CheckBox("Mods");
    private final CheckBox songExport = new CheckBox("Songs");
    private final CheckBox selectedMods = new CheckBox("Only selected mods");
    private final ArrayList<CheckBox> modsCheckBoxes = new ArrayList<>();
    private final ArrayList<CheckBox> songCheckBoxes = new ArrayList<>();

    private final Button exportButton = new Button("Export");

    public void start(Stage stage) {
        ExcelApp.stage = stage;
        stage.setScene(scene);
        stage.setTitle("ExcelApp");
        root.setId("root_excel");
        stage.initStyle(StageStyle.UTILITY);
        stage.setResizable(false);
        stage.setWidth(400);
        stage.setHeight(650);

        exportButton.setMinSize(60, 30);
        exportButton.setMaxSize(exportButton.getMinWidth(), exportButton.getMinHeight());
        AnchorPane.setBottomAnchor(exportButton, 10.0);
        AnchorPane.setLeftAnchor(exportButton, (stage.getWidth() - exportButton.getMaxWidth()) / 2);

        modsExport.setMinSize(60, 20);
        modsExport.setMaxSize(modsExport.getMinWidth(), modsExport.getMinHeight());
        AnchorPane.setTopAnchor(modsExport, 20.0);
        AnchorPane.setLeftAnchor(modsExport, 10.0);

        songExport.setMinSize(60, 20);
        songExport.setMaxSize(songExport.getMinWidth(), songExport.getMinHeight());
        AnchorPane.setTopAnchor(songExport, 20.0);
        AnchorPane.setLeftAnchor(songExport, 200.0);

        selectedMods.setMinSize(140, 20);
        selectedMods.setMaxSize(selectedMods.getMinWidth(), selectedMods.getMinHeight());
        AnchorPane.setBottomAnchor(selectedMods, 10.0);
        AnchorPane.setRightAnchor(selectedMods, 10.0);

        initModsCheckboxes();
        initSongCheckboxes();

        addExitEvent(e -> {
            // TODO
            writeOldSelected(null);
            stage.close();
        });

        exportButton.setOnAction(e -> exportExcel());
        root.getChildren().addAll(exportButton, modsExport, songExport, selectedMods);
        stage.show();
        setStyle();
    }

    private File selectOutput() {
        try {
            return ChooserAlternate.chooseSaveXLS().getFile();
        } catch (IncorrectFile e) {
            return null;
        }
    }

    @Override
    public void set(String pathToCss) {
        scene.getStylesheets().clear();
        scene.getStylesheets().setAll(pathToCss);
    }

    private void initModsCheckboxes() {
        HashMap<ModsExcel, Boolean> oldStates = readOldModsSelected();
        for (int i = 0; i < ModsExcel.values().length; i++) {
            ModsExcel toSet = ModsExcel.values()[i];
            CheckBox box = new CheckBox(toSet.getName());
            box.setSelected(oldStates.get(ModsExcel.values()[i]));
            AnchorPane.setLeftAnchor(box, 20.0);
            AnchorPane.setTopAnchor(box, 30.0 + (i + 1) * 20);

            modsCheckBoxes.add(box);
        }

        root.getChildren().addAll(modsCheckBoxes);
    }

    private void initSongCheckboxes() {
        HashMap<SongExcel, Boolean> oldStates = readOldSongsSelected();
        for (int i = 0; i < SongExcel.values().length; i++) {
            SongExcel toSet = SongExcel.values()[i];
            CheckBox box = new CheckBox(toSet.getName());
            box.setSelected(oldStates.get(SongExcel.values()[i]));
            AnchorPane.setLeftAnchor(box, 210.0);
            AnchorPane.setTopAnchor(box, 30.0 + (i + 1) * 20);

            songCheckBoxes.add(box);
        }

        root.getChildren().addAll(songCheckBoxes);
    }

    public void addExitEvent(EventHandler<WindowEvent> e) {
        root.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_HIDDEN, e);
        root.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_HIDING, e);
        root.getScene().getWindow().addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, e);
    }

    private HashMap<SongExcel, Boolean> readOldSongsSelected() {
        HashMap<SongExcel, Boolean> output = new HashMap<>();

        for (SongExcel excel : SongExcel.values()) {
            output.put(excel, false);
        }

        return output;
    }

    private HashMap<ModsExcel, Boolean> readOldModsSelected() {
        HashMap<ModsExcel, Boolean> output = new HashMap<>();
        // TODO

        for (ModsExcel excel : ModsExcel.values()) {
            output.put(excel, false);
        }

        return output;
    }

    private void writeOldSelected(ArrayList<CheckBox> output) {
        // TODO

    }

    private void exportExcel() {
        try {
            File output = selectOutput();
            if (output == null) return;
            LogWorker.out(LogLevel.INFO, LogType.EXCEL, this.getClass(), "Start excel export");

            ArrayList<Mods> outMods = new ArrayList<>();
            ArrayList<Songs> outSongs = new ArrayList<>();

            if (selectedMods.isSelected()) {
                outMods.addAll(Components.modsBase.getSelected());
                if (outMods.size() <= 0) {
                    LogWorker.out(LogLevel.INFO, LogType.EXCEL, this.getClass(), "No mods selected. End excel export");
                    return;
                }
                outSongs.addAll(SongLogic.findSongs(Globals.SONG_LIST, outMods));
            } else {
                outMods = Globals.MOD_LIST;
                outSongs = Globals.SONG_LIST;
            }

            FileOutputStream file = new FileOutputStream(output);
            HSSFWorkbook workbook = new HSSFWorkbook();
            if (modsExport.isSelected()) {
                ModsSheet modsSheet = new ModsSheet(workbook);
                ArrayList<ModsExcel> modsOutput = new ArrayList<>();
                for (CheckBox box : modsCheckBoxes) {
                    if (box.isSelected())
                        modsOutput.add(ModsExcel.getByName(box.getText()));
                }
                modsSheet.fill(outMods, modsOutput);
            }
            if (songExport.isSelected()) {
                SongSheet songSheet = new SongSheet(workbook);
                ArrayList<SongExcel> songOutput = new ArrayList<>();
                for (CheckBox box : songCheckBoxes)
                    if (box.isSelected())
                        songOutput.add(SongExcel.getByName(box.getText()));
                songSheet.fill(outSongs, songOutput);
            }

            workbook.write(file);
            file.close();
            workbook.close();
            LogWorker.out(LogLevel.INFO, LogType.EXCEL, this.getClass(), "End excel export");
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.EXCEL, this.getClass(), "Can't export excel.", e);
        }
        stage.close();
    }

    public static void close() {
        if (stage != null)
            stage.close();
    }


}
