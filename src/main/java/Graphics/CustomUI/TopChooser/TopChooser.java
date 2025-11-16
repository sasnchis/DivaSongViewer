package Graphics.CustomUI.TopChooser;

import Graphics.Apps.ExcelApp.ExcelApp;
import Graphics.Apps.Main.Components;
import Graphics.Apps.Main.UI_Base;
import Graphics.Apps.PV_Viewer.PV_Viewer_Main;
import Graphics.Apps.SprDbApp.SprDbApp;
import Interfaces.Resizeable;
import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import Utility.Logs;
import Settings.ProgramStatus;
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

import static Graphics.Apps.Main.Components.*;

public class TopChooser extends AnchorPane implements Stylized, Resizeable {
    private final TopToggleButton modsChoose = new TopToggleButton("Mods");
    private final TopToggleButton songChoose = new TopToggleButton("Songs");
//    private final TopToggleButton pvdbTool = new TopToggleButton("PvDbTool");
    private final ToggleGroup toggleGroup = new ToggleGroup();
    private final TopToggleButton excelChoose = new TopToggleButton("ExcelExport");
    private final TopToggleButton sprDbTool = new TopToggleButton("SprDbTool");
//    private final TopToggleButton scriptViewTool = new TopToggleButton("ScriptView");
//    private final TopToggleButton notifications = new TopToggleButton("Notifications");


    public TopChooser() {
        sprDbTool.setOnAction(e -> {
            if (sprDbTool.isSelected()) {

                SprDbApp app = new SprDbApp();
                app.start(new Stage());
                app.addExitEvent(we -> {
                    sprDbTool.setSelected(false);
                });
            }
        });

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
        toggleGroup.getToggles().add(modsChoose);
        toggleGroup.getToggles().add(songChoose);
//        toggleGroup.getToggles().add(pvdbTool);
        AnchorPane.setLeftAnchor(modsChoose, 5.0);
        AnchorPane.setLeftAnchor(songChoose, 110.0);
//        AnchorPane.setLeftAnchor(pvdbTool, 215.0);
        AnchorPane.setLeftAnchor(excelChoose, 320.0);
        AnchorPane.setLeftAnchor(sprDbTool, 425.0);
//        AnchorPane.setLeftAnchor(scriptViewTool, 530.0);

//        AnchorPane.setRightAnchor(notifications, 5.0);

        getChildren().add(modsChoose);
        getChildren().add(songChoose);
        getChildren().add(excelChoose);
//        getChildren().add(pvdbTool);
        getChildren().add(sprDbTool);
//        getChildren().add(scriptViewTool);
//        getChildren().add(notifications);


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
//            System.out.println("TRY LOAD MODS");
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
        UI_Base.resize(UI_Base.baseStage.getWidth(), UI_Base.baseStage.getHeight());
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
                Logs.out(LogsTypes.CRITICAL, "Theme not exists for " + getClass());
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
        Logs.out(LogsTypes.CRASH, "Incorrect selection group. " + getClass());
        throw new RuntimeException("Incorrect selection group.");
    }
}
