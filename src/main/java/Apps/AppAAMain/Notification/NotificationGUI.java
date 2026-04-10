package Apps.AppAAMain.Notification;

import Apps.AppAAMain.Components;
import Apps.AppAAMain.UI_Base;
import Apps.CustomUINodes.CustomUI.TopChooser.NotificationIcon;
import LogicAndObjects.Interfaces.Stylized;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.util.ArrayList;
import java.util.List;

public class NotificationGUI implements Stylized {
    // Icon and isOpened value
    private static final NotificationIcon notificationIcon = new NotificationIcon();
    private static boolean isOpen = false;
    // GUI
    private final AnchorPane base = new AnchorPane();
    private final TextFlow textOutput = new TextFlow();
    private final ScrollPane textScroll = new ScrollPane(textOutput);
    //    private final TextFields
    private final ComboBox<NotificationVariant> chooseVariant = new ComboBox<>();
    private final ComboBox<LogLevel> logFilter = new ComboBox<>();

    public NotificationGUI() {
        base.setMinSize(500, 150);
        base.setMaxSize(500, 150);
        base.setBackground(new Background(new BackgroundFill(Color.WHITESMOKE, new CornerRadii(5), null)));

        logFilter.setMinSize(100, 25);
        logFilter.setMaxSize(100, 25);
        logFilter.setItems(FXCollections.observableArrayList(LogLevel.values()));
//        logFilter.setValue(LogLevel.WARNING);
        logFilter.getSelectionModel().selectedItemProperty().addListener((item, oldItem, newItem) -> {

            NotificationWorker.update();
        });

        chooseVariant.setItems(FXCollections.observableArrayList(NotificationVariant.values()));
        chooseVariant.getSelectionModel().selectedItemProperty().addListener((item, oldItem, newItem) -> {
            switch (newItem) {
                case LOGS:
                    logFilter.setValue(LogLevel.WARNING);
                    break;
                case CHECKER:

                default:
                    break;
            }

        });
        chooseVariant.setValue(NotificationVariant.LOGS);


        textOutput.setMinWidth(base.getMinWidth());
        textOutput.setMaxWidth(base.getMaxWidth());

        textScroll.setMinSize(base.getMinWidth(), base.getMinHeight() - logFilter.getMinHeight() - 2);
        textScroll.setMaxSize(base.getMaxWidth(), base.getMaxHeight() - logFilter.getMaxHeight() - 2);
        textScroll.setFitToWidth(true);

        AnchorPane.setTopAnchor(textScroll, 22.0);
        base.getChildren().add(textScroll);
        base.getChildren().add(logFilter);
    }

    public boolean isOpen() {
        return isOpen;
    }

    private void closeGUI() {
        UI_Base.baseStage.getRoot().getChildren().remove(base);

        isOpen = false;
    }

    private void openGUI() {
        setStyle();
        AnchorPane.setTopAnchor(base, Components.topChooser.getHeight() + UI_Base.baseStage.getTop().getHeight() - 5);
        AnchorPane.setRightAnchor(base, 15.0);
        UI_Base.baseStage.getRoot().getChildren().add(base);

        NotificationWorker.update();
        isOpen = true;
    }

    public void updateText(String s) {
//        if (Thread.currentThread().getName().equals("JavaFX Application Thread"))
//            textOutput.getChildren().addAll(highlightTextAsList(s));
        Platform.runLater(() -> {
            textOutput.getChildren().clear();
            textOutput.getChildren().addAll(highlightTextAsList(s));
        });
    }

    public LogLevel getChooseLogLevel() {
        return logFilter.getValue();
    }

    public NotificationVariant getNotificationVariant() {
        return chooseVariant.getValue();
    }

    public NotificationIcon getIcon() {
        notificationIcon.addEventHandler(MouseEvent.MOUSE_PRESSED, (me) -> {
            if (me.isPrimaryButtonDown()) {
                if (isOpen)
                    closeGUI();
                else
                    openGUI();
            }
        });
        return notificationIcon;
    }

    public List<Text> highlightTextAsList(String text) {
        List<Text> output = new ArrayList<>();
        if (text == null || text.isEmpty()) {
            return output;
        }
        for (String line : text.split("\n")) {
            Text textNode = new Text(line + "\n");
            applyHighlighting(textNode, line);
            output.add(textNode);
        }
        return output;
    }


    private void applyHighlighting(Text textNode, String line) {
        if (line.contains("[WARNING]")) {
            textNode.setStyle("-fx-font-weight: bold; -fx-fill: #989801");
            return;
        }
        if (line.contains("[CRITICAL]")) {
            textNode.setStyle("-fx-font-weight: bold; -fx-fill: DARKRED");
            return;
        }
        textNode.setStyle("-fx-fill: BLACK");
    }

}
