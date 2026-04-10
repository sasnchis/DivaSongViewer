package Apps.CustomUINodes.CustomUI.Top;


import Apps.AppAAMain.Components;
import Apps.AppAAMain.UI_Base;
import LogicAndObjects.Interfaces.Stylized;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import static Apps.AppAAMain.UI_Base.baseStage;

public class ExpandButton extends AnchorPane implements Stylized {
    private boolean expanded = false;
    private boolean before = false;
    private double[] oldScene;

    public ExpandButton() {
        this.setId("expand_button");
        this.setWidth(40);
        this.setHeight(20);
        setStyle();
        updateIcon();

        addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            if (mouseEvent.isPrimaryButtonDown()) {
                before = true;
            }
        });
        addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
            if (before)
                expand();
        });
    }

    public void updateIcon() {
        this.getChildren().setAll(getIcon(expanded));
    }

    public void expand() {
        if (!expanded) {
            oldScene = new double[]{
                    Components.scene.getWindow().getX(),
                    Components.scene.getWindow().getY(),
                    Components.scene.getWindow().getWidth(),
                    Components.scene.getWindow().getHeight()};
            Components.scene.getWindow().setX(0);
            Components.scene.getWindow().setY(0);
            Components.scene.getWindow().setWidth(baseStage.SCREEN_BOUNDS.getWidth());
            Components.scene.getWindow().setHeight(baseStage.SCREEN_BOUNDS.getHeight());
        } else {
            Components.scene.getWindow().setX(oldScene[0]);
            Components.scene.getWindow().setY(oldScene[1]);
            Components.scene.getWindow().setWidth(oldScene[2]);
            Components.scene.getWindow().setHeight(oldScene[3]);
        }

        UI_Base.resizeStyle(Components.scene.getWindow().getWidth(), Components.scene.getWindow().getHeight());
        expanded = !expanded;
        updateIcon();
    }

    private Canvas getIcon(boolean expanded) {
        Canvas canvas = new Canvas();
        canvas.setWidth(40);
        canvas.setHeight(18);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setLineWidth(1.5);
        if (expanded) {
            gc.strokeRect(15, 2.225, 12.5, 12.5);
        }
        gc.strokeRect(13.725, 3.725, 12.5, 12.5);
        return canvas;
    }

    public boolean isExpanded() {
        return expanded;
    }
}
