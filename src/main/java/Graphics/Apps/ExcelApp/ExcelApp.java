package Graphics.Apps.ExcelApp;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Graphics.Apps.Chooser.ChooserAlternate;
import Graphics.Apps.Main.Components;
import Interfaces.Stylized;
import Objects.Mods.Mods;
import Objects.Mods.ModsExcel;
import Objects.Mods.ModsSheet;
import Resourses.App.Globals;
import Objects.Songs.SongExcel;
import Objects.Songs.SongLogic.SongLogic;
import Objects.Songs.SongSheet;
import Objects.Songs.Songs;
import Utility.Logs;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.WindowEvent;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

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
            Logs.out(LogsTypes.INFO, "START EXCEL");

            ArrayList<Mods> outMods = new ArrayList<>();
            ArrayList<Songs> outSongs = new ArrayList<>();

            if (selectedMods.isSelected()) {
                outMods.addAll(Components.modsBase.getSelected());
                if (outMods.size() <= 0) {
                    Logs.out(LogsTypes.INFO, "No mods selected");
                    return;
                }
                outSongs.addAll(SongLogic.findSongs(Globals.SONG_LIST, outMods));
            } else {
                outMods = Globals.MOD_LIST;
                outSongs = Globals.SONG_LIST;
            }

            FileOutputStream file = new FileOutputStream(output);
            XSSFWorkbook workbook = new XSSFWorkbook();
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
            Logs.out(LogsTypes.INFO, "END EXCEL");
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Can't export excel, error " + e.getMessage());
            e.printStackTrace();
        }
        stage.close();
    }

    public static void close() {
        if (stage != null)
            stage.close();
    }


}
