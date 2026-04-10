package Apps.AppSettings;


import Apps.CustomWindowApp;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import GlobalResourses.App.Globals;
import Apps.AppSettings.SettingExamples.SettingBaseGUI;
import Apps.AppSettings.SettingExamples.SettingFileChooser;
import Apps.AppSettings.SettingExamples.SettingsChoiceBox;

import java.util.ArrayList;

public class SettingsGUI {
    public static CustomWindowApp stage;

    private static boolean isInit = false;

    public static void showGUI() {
        init();
        stage.show();
    }

    public static void closeGUI() {
        stage.close();
    }

    public static void init() {
        if (isInit) return;

        stage = new CustomWindowApp();
        stage.setStageStyle(false, "SongViewer Settings", 600, 800);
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

        SettingBaseGUI dmmFile = new SettingFileChooser(ProgramSettings.DMM_PATH, "DivaModManager:");
        dmmFile.setOffset(150);
        dmmFile.init(600, 20);
        dmmFile.setPosition(0, 75);
        stage.getRoot().getChildren().add(dmmFile.getBase());


        ArrayList<PvDb_2_Type> songNameTypes = new ArrayList<>();
        songNameTypes.add(PvDb_2_Type.song_name);
        songNameTypes.add(PvDb_2_Type.song_name_en);
        songNameTypes.add(PvDb_2_Type.song_name_reading);
        SettingBaseGUI songName = new SettingsChoiceBox<>(ProgramSettings.SONGNAME_LANGUAGE, "SongName Lang:", songNameTypes);
        songName.setOffset(150);
        songName.init(250, 30);
        songName.setPosition(0, 100);
        stage.getRoot().getChildren().add(songName.getBase());

        stage.move(20, 20);

        stage.setSize(600, 800);
        isInit = true;
    }
}
