package Apps.CustomUINodes.CustomUI.Canvas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class CrossIcon extends Canvas {
    public CrossIcon() {
        this.setWidth(17.5);
        this.setHeight(17.5);
        GraphicsContext gc = getGraphicsContext2D();
        gc.setLineWidth(1.5);
        gc.strokeLine(4, 4, 13.5, 13.5);
        gc.strokeLine(13.5, 4, 4, 13.5);
    }
}
