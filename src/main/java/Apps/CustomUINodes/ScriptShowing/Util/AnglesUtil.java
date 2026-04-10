package Apps.CustomUINodes.ScriptShowing.Util;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;


public class AnglesUtil extends Canvas {
    public Canvas get(double sizeX, double sizeY) {
        GraphicsContext gc = getGraphicsContext2D();
        setWidth(sizeX);
        setHeight(sizeY);
        double x0 = 230;
        double y0 = 200;
        double dist = 200;
        for (int angle = 0; angle < 360; angle+=45) {
            double angleRad = Math.toRadians(angle);
            double x = x0 + dist*Math.cos(angleRad);
            double y = y0 + dist*Math.sin(angleRad);
            gc.strokeLine(x0, y0, x, y);
        }
        return this;
    }
}
