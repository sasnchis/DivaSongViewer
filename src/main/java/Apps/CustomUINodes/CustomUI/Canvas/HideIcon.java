package Apps.CustomUINodes.CustomUI.Canvas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Paint;

public class HideIcon extends Canvas {
    public HideIcon() {
        this.setWidth(17.5);
        this.setHeight(17.5);
        GraphicsContext gc = getGraphicsContext2D();
        gc.setFill(Paint.valueOf("#e1cc4f"));
        gc.fillOval(0, 0, 17.5, 17.5);
        gc.setLineWidth(1.5);
        gc.strokeText("H", 4.5, 12.5);
    }
}
