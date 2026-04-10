package Apps.CustomUINodes.CustomUI.TopChooser;

import Apps.AppExcel.ExcelApp.ExcelApp;
import Apps.AppAAMain.Components;
import Apps.AppAAMain.UI_Base;
import Apps.AppSpriteDatabase.SprDbApp.SprDbApp;
import Apps.AppAAMain.Notification.NotificationGUI;
import Apps.CustomUINodes.CustomUI.Design.UpdateButton;
import LogicAndObjects.Interfaces.Resizeable;
import Apps.CustomUINodes.Patterns.Styles;
import LogicAndObjects.Interfaces.Stylized;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import Apps.AppSettings.ProgramStatus;
import Threads.ThreadModsLoader;
import Threads.ThreadSongLoader;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;

import static Apps.AppAAMain.Components.*;

public class TopChooser extends AnchorPane implements Stylized, Resizeable {
    private final TopToggleButton modsChoose = new TopToggleButton("Mods");
    private final TopToggleButton songChoose = new TopToggleButton("Songs");
//    private final TopToggleButton pvdbTool = new TopToggleButton("PvDbTool");
    private final ToggleGroup toggleGroup = new ToggleGroup();
    private final TopToggleButton excelChoose = new TopToggleButton("ExcelExport");
    private final TopToggleButton sprDbTool = new TopToggleButton("SprDbTool");
//    private final TopToggleButton scriptViewTool = new TopToggleButton("ScriptView");
//    private final TopToggleButton notifications = new TopToggleButton("LogsAndNotifications");

    private final NotificationGUI notificationGUI = new NotificationGUI();
    public static UpdateButton updateButton = new UpdateButton(30, 30);

    public TopChooser() {
        NotificationIcon notificationIcon = notificationGUI.getIcon();
        updateButton.setOnAction(e -> {
            ProgramStatus.MODS_UPDATED.set(false);
            ProgramStatus.SONG_UPDATED.set(false);
            new ThreadModsLoader().run();
            new ThreadSongLoader().run();
        });
        getChildren().addAll(notificationIcon, updateButton);
        AnchorPane.setRightAnchor(notificationIcon, 5.0);
        AnchorPane.setRightAnchor(updateButton, 35.0);
        // Sprite Database Tool
        sprDbTool.setOnAction(e -> {
            if (sprDbTool.isSelected()) {

                SprDbApp app = new SprDbApp();
                app.start(new Stage());
                app.addExitEvent(we -> {
                    sprDbTool.setSelected(false);
                });
            }
        });
        AnchorPane.setLeftAnchor(sprDbTool, 425.0);
        getChildren().add(sprDbTool);

        // Script View
//        scriptViewTool.setOnAction(e -> {
//            if (songBase.getSelectedSong() != null)
//                if (scriptViewTool.isSelected()) {
//                    PV_Viewer_Main app = new PV_Viewer_Main();
//                    app.start(new Stage(), songBase.getSelectedSong());
//                    app.addExitEvent(we -> {
//                        scriptViewTool.setSelected(false);
//                    });
//                } else {
//                    PV_Viewer_Main.close();
//                }
//        });
//        AnchorPane.setLeftAnchor(scriptViewTool, 530.0);
//        getChildren().add(scriptViewTool);

        // PvDb Tool
//        toggleGroup.getToggles().add(pvdbTool);
//        AnchorPane.setLeftAnchor(pvdbTool, 215.0);
//        getChildren().add(pvdbTool);
//        AnchorPane.setLeftAnchor(pvdbTool, 215.0);

        // Apps.AppExcel.Excel export Tool
        excelChoose.setOnAction(e -> {
            try {
                if (excelChoose.isSelected()) {
                    ExcelApp app = new ExcelApp();
                    app.start(new Stage());
                    app.addExitEvent(we -> {
                        excelChoose.setSelected(false);
                    });
                } else {
                    ExcelApp.close();
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        AnchorPane.setLeftAnchor(excelChoose, 320.0);


        toggleGroup.getToggles().add(modsChoose);
        toggleGroup.getToggles().add(songChoose);
        AnchorPane.setLeftAnchor(modsChoose, 5.0);
        AnchorPane.setLeftAnchor(songChoose, 110.0);
        getChildren().add(modsChoose);
        getChildren().add(songChoose);
        getChildren().add(excelChoose);


        setStyle();


        toggleGroup.selectedToggleProperty().addListener((obs, old, newToggled) -> {
            if (newToggled == null) {
                old.setSelected(true);
                return;
            }
            selection(newToggled);
        });
        new Thread(() -> {
            try {
                while (!ProgramStatus.DIVA_PATH_COMPLETE.get())
                    Thread.sleep(100);
            } catch (Exception ignored) {
            }
            Platform.runLater(() -> {
                modsChoose.setSelected(true);
                selection(modsChoose);
            });
        }).start();

    }

    private void selection(Toggle newToggled) {
        if (newToggled == modsChoose) {
            modsBase.select();
            base = modsBase;
        } else if (newToggled == songChoose) {
            songBase.select();
            base = songBase;
        }
//        else if (newToggled == pvdbTool) {
//
//        }
        Components.setRoot();
        UI_Base.resizeStyle(UI_Base.baseStage.getWidth(), UI_Base.baseStage.getHeight());
        AnchorPane.setTopAnchor(base, 65.0);
    }

    @Override
    public void setSize(double width, double height) {
        setMaxSize(width, 30);
        setMinSize(width, 30);
    }


    @Override
    public void setStyle(Styles style) {
        Paint back;
        switch (style) {
            case Light:
                back = Color.WHITE;
                break;
            case Dark:
                back = Color.GRAY;
                break;
            default:
                LogWorker.out(LogLevel.CRASH, LogType.GENERAL, getClass(), "Theme not found.");
                throw new RuntimeException();
        }
        setBackground(new Background(new BackgroundFill(back, CornerRadii.EMPTY, Insets.EMPTY)));

        for (Node node : getChildren()) {
            if (node instanceof Stylized) {
                ((Stylized) node).setStyle(style);
            }
        }
    }

    public void choose(String buttonName) {
        buttonName += "'";
        for (Toggle toggle : toggleGroup.getToggles()) {
            if (toggle.toString().endsWith(buttonName)) {
                toggle.setSelected(true);
                return;
            }
        }
        LogWorker.out(LogLevel.CRASH, LogType.GENERAL, getClass(), "Incorrect selection group.");
        throw new RuntimeException("Incorrect selection group.");
    }

    public String getSelection() {
        Toggle toggle = toggleGroup.getSelectedToggle();
        if (toggle instanceof TopToggleButton) {
            return ((TopToggleButton) toggle).getText();
        }
        throw new RuntimeException();
    }

    public NotificationGUI getNotificationGUI() {
        return notificationGUI;
    }
}
