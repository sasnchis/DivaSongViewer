package Graphics.Apps;

import CustomExceptions.LogsTypes;
import Graphics.CustomUI.Top.UI_Top;
import Graphics.Patterns.Styles;
import Interfaces.Resizeable;
import Utility.Logs;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;


public class CustomWindowApp extends Stage {
    private AnchorPane root;
    private UI_Top top;


    public void setStageStyle(boolean resizable, String title, double minWidth, double minHeight, String top_id) {
        setResizable(resizable);
        initStyle(StageStyle.TRANSPARENT);
        root = new AnchorPane();
        Scene scene = new Scene(root);
        top = new UI_Top(top_id);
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
                Logs.out(LogsTypes.CRITICAL, "Theme not exists in " + getClass());
                throw new RuntimeException();
        }
    }

    public void move(double x, double y) {
        this.getScene().getWindow().setX(x);
        this.getScene().getWindow().setY(y);
    }

    public void setStyle(double width, double height) {
        for (Node node : root.getChildren())
            if (node instanceof Resizeable)
                ((Resizeable) node).setSizeBranch(width, height);
    }
}
