package Apps.AppAAMain;

import Apps.CustomWindowApp;
import Apps.AppAAMain.Base.ModsBase;
import Apps.AppAAMain.Base.SongBase;
import Apps.CustomUINodes.Helpers.ResizeListener;
import Apps.HotkeysForApps.HotKeyEventHelper;
import Apps.HotkeysForApps.HotKeyListUIBase;
import LogicAndObjects.Interfaces.MyAction;
import Apps.CustomUINodes.Patterns.Styles;
import LogicAndObjects.Interfaces.Stylized;
import Apps.CustomUINodes.Updater.StarterUpdaters;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import GlobalResourses.App.Globals;
import Apps.AppSettings.ProgramSettings;
import Apps.AppSettings.ProgramStatus;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.ArrayList;

import static Apps.AppAAMain.Components.*;


public class UI_Base extends Application implements Stylized {
//    public static Rectangle2D SCREEN_BOUNDS;

    public static double minWidth = 1200;
    public static double minHeight = 800;
    public static CustomWindowApp baseStage;

    public static ArrayList<EventHandler<KeyEvent>> hotKeyEvents = new ArrayList<>();

    @Override
    public void start(Stage stage) throws Exception {
        try {
            Globals.STYLE.set(Styles.Dark);
//            SCREEN_BOUNDS = Screen.getPrimary().getVisualBounds();
            baseStage = new CustomWindowApp();

            baseStage.setStageStyle(true, "SongViewer", minWidth, minHeight);
            baseStage.getTop().addExpandButton();
            baseStage.getTop().addSettingsButton();
            baseStage.getTop().getExitButton().bindExitProgram();
            StarterUpdaters.start();
            Components.init(baseStage);
            ProgramSettings.loadAll();
            setStyle();

            baseStage.getScene().getWindow()
                    .addEventHandler(WindowEvent.WINDOW_CLOSE_REQUEST, windowEvent -> {
                        Platform.exit();
                        System.exit(0);
                    });
            resizeStyle(minWidth, minHeight);
            baseStage.show();
            initHotkeysForBase();

            baseStage.addResizeOption();
            baseStage.addAfterResizeAction(() -> resizeStyle(baseStage.getWidth(), baseStage.getHeight()));
            ResizeListener.addListenerDeeply(modsBase, baseStage.getResizeListener());
            ResizeListener.addListenerDeeply(songBase, baseStage.getResizeListener());

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    public static void StartFX() {
        launch();
    }

    @Override
    public void setStyle(Styles style) {
        baseStage.getRoot().setBackground(baseStage.getStyleBackground(style));
    }

    public static void resizeStyle(double width, double height) {
        if (!ProgramStatus.GRAPHICS_INIT.get()) return;
        baseStage.getTop().setSize(width, 20);
        Components.topChooser.setSize(width, 30);
        baseStage.setSize(width, height);
    }

    public static void initHotkeysForBase() {
        LogWorker.out(LogLevel.INFO, LogType.GENERAL, UI_Base.class, "Initialize hotkeys...");
        for (EventHandler<KeyEvent> e : hotKeyEvents) {
            baseStage.getRoot().removeEventHandler(KeyEvent.KEY_PRESSED, e);
        }
        addHotKey(HotKeyListUIBase.MOD_LIST_SELECTOR, () -> topChooser.choose("Mods"));
        addHotKey(HotKeyListUIBase.SONG_LIST_SELECTOR, () -> topChooser.choose("Songs"));
        addHotKey(HotKeyListUIBase.SEARCH, () -> {
            String current = topChooser.getSelection();
            switch (current) {
                case "Mods":
                    ModsBase.selectSearch();
                    break;
                case "Songs":
                    SongBase.selectSearch();
                    break;
                default:
                    break;
            }
        });
        addHotKey(HotKeyListUIBase.TABLE_SELECTOR, () -> {
            String current = topChooser.getSelection();
            switch (current) {
                case "Mods":
                    ModsBase.selectTable();
                    break;
                case "Songs":
                    SongBase.selectTable();
                    break;
                default:
                    break;
            }
        });

        addHotKey(HotKeyListUIBase.SELECT_IN_DIVA, () -> {
            songBase.getSelectedSong().selectInDiva();
        });
        LogWorker.out(LogLevel.INFO, LogType.GENERAL, UI_Base.class, "Initialization hotkeys complete.");
    }

    private static void addHotKey(HotKeyListUIBase key, MyAction action) {
        EventHandler<KeyEvent> modsSelector = HotKeyEventHelper.getEvent(key, action);
        hotKeyEvents.add(modsSelector);
        baseStage.getRoot().addEventHandler(KeyEvent.KEY_PRESSED, modsSelector);
    }
}


