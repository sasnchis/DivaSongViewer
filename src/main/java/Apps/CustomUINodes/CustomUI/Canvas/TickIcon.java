package Apps.CustomUINodes.CustomUI.Canvas;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Paint;

public class TickIcon extends Canvas {

    public TickIcon() {
        this.setWidth(17.5);
        this.setHeight(17.5);
        GraphicsContext gc = getGraphicsContext2D();
        gc.setFill(Paint.valueOf("#33AA33"));
        gc.fillOval(0, 0, 17.5,17.5);
        gc.setLineWidth(1.5);
        gc.strokeLine(5,9,9,13);
        gc.strokeLine(9, 13, 13, 3);
//        BorderPane.setAlignment(canvas, Pos.CENTER);
//        this.getChildren().add(canvas);
    }
}
