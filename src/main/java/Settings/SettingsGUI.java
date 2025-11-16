package Settings;


import Graphics.Apps.CustomWindowApp;
import Objects.PVDB.PvDbTypes.PvDb_2_Type;
import Resourses.App.Globals;
import Settings.SettingExamples.SettingBaseGUI;
import Settings.SettingExamples.SettingFileChooser;
import Settings.SettingExamples.SettingsChoiceBox;

import java.util.ArrayList;

public class SettingsGUI {
    public static CustomWindowApp stage;

    private static boolean isInit = false;

    public static void showGUI() {
        init();
        stage.show();
    }

    public static void init() {
        if (isInit) return;

        stage = new CustomWindowApp();
        stage.setStageStyle(false, "SongViewer Settings", 600, 800, "ui_top");
        stage.getRoot().setBackground(stage.getStyleBackground(Globals.STYLE.getValue()));
        stage.getTop().getExitButton().bindCloseStage(stage);
        stage.getTop().setTitle("SongViewer settings", true);

        SettingBaseGUI divaFile = new SettingFileChooser(ProgramSettings.DIVA_PATH, "DIVA:");
        divaFile.setOffset(150);
        divaFile.init(600, 20);
        divaFile.setPosition(0, 25);
        stage.getRoot().getChildren().add(divaFile.getBase());

        SettingBaseGUI databaseFile = new SettingFileChooser(ProgramSettings.DATABASE_CONVERTOR, "DBConvertor:");
        databaseFile.setOffset(150);
        databaseFile.init(600, 20);
        databaseFile.setPosition(0, 50);
        stage.getRoot().getChildren().add(databaseFile.getBase());

        ArrayList<PvDb_2_Type> songNameTypes = new ArrayList<>();
        songNameTypes.add(PvDb_2_Type.song_name);
        songNameTypes.add(PvDb_2_Type.song_name_en);
        songNameTypes.add(PvDb_2_Type.song_name_reading);
        SettingBaseGUI songName = new SettingsChoiceBox<>(ProgramSettings.SONGNAME_LANGUAGE, "SongName Lang:", songNameTypes);
        songName.setOffset(150);
        songName.init(250, 30);
        songName.setPosition(0, 75);
        stage.getRoot().getChildren().add(songName.getBase());

        stage.move(20, 20);

        stage.setStyle(600, 800);
        isInit = true;
    }
}
