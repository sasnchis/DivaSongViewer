package Apps;

import Apps.CustomUINodes.CustomUI.Top.UI_Top;
import Apps.CustomUINodes.Helpers.ResizeListener;
import Apps.CustomUINodes.Patterns.Styles;
import LogicAndObjects.Interfaces.MyAction;
import LogicAndObjects.Interfaces.Resizeable;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import javafx.geometry.Insets;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


public class CustomWindowApp extends Stage {
    private AnchorPane root;
    private UI_Top top;
    private ResizeListener resizeListener;
    public Rectangle2D SCREEN_BOUNDS;

    public void setStageStyle(boolean resizable, String title, double minWidth, double minHeight) {
        SCREEN_BOUNDS = Screen.getPrimary().getVisualBounds();
        setResizable(resizable);
        initStyle(StageStyle.TRANSPARENT);
        root = new AnchorPane();
        Scene scene = new Scene(root);
        top = new UI_Top("ui_top");
        super.setScene(scene);
        setTitle(title);
        top.addMoveSceneHandler(scene);

        setWidth(minWidth);
        setHeight(minHeight);
        setMinWidth(minWidth);
        setMinHeight(minHeight);
        top.setSize(minWidth, minHeight);

        root.getChildren().setAll(top);
    }

    public UI_Top getTop() {
        return top;
    }

    public AnchorPane getRoot() {
        return root;
    }

    public Background getStyleBackground(Styles style) {
        CornerRadii cornerRadii = CornerRadii.EMPTY;
        switch (style) {
            case Light:
                return new Background(new BackgroundFill(Color.WHITE, cornerRadii, Insets.EMPTY));
            case Dark:
                return new Background(new BackgroundFill(Color.valueOf("#303030"), cornerRadii, Insets.EMPTY));
            default:
                LogWorker.out(LogLevel.CRITICAL, LogType.GENERAL, this.getClass(), "Theme not exists.");
                throw new RuntimeException();
        }
    }

    public void move(double x, double y) {
        this.getScene().getWindow().setX(x);
        this.getScene().getWindow().setY(y);
    }

    public void setSize(double width, double height) {
        for (Node node : root.getChildren())
            if (node instanceof Resizeable)
                ((Resizeable) node).setSizeBranch(width, height);
    }

    public void addResizeOption() {
        if (resizeListener != null) return;
        resizeListener = new ResizeListener(this);
        resizeListener.addResizeListener();
    }

    public void addAfterResizeAction(MyAction action) {
        resizeListener.setActionAfterResize(action);
    }

    public ResizeListener getResizeListener() {
        return resizeListener;
    }
}
