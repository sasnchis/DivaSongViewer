package Graphics.Apps.PV_Viewer;

import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import Utility.Logs;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Grid extends Canvas implements Stylized {
    private final GraphicsContext gc;
    private double sizeX, sizeY;

    private static final int x_num = 8 * 18;
    private static final int y_num = 8 * 7;

    private static double sizeLineSmall = 0.15;
    private static double sizeLineDefault = 0.8;
    private static double sizeLineCross = 2.0;

    protected Grid(double sizeX, double sizeY) {
        this.setWidth(sizeX);
        this.setHeight(sizeY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        gc = this.getGraphicsContext2D();
        draw();
    }

    protected void setSize(double sizeX, double sizeY) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
    }

    protected void draw() {
        gc.clearRect(0, 0, sizeX, sizeY);
        double oneX = sizeX / x_num;
        double oneY = sizeY / y_num;
        for (int y = 0; y <= y_num; y++) { // Horizontal lines
            if (y % 8 == 0)
                gc.setLineWidth(sizeLineDefault);
            else
                gc.setLineWidth(sizeLineSmall);
            gc.strokeLine(0, y * oneY, sizeX, y * oneY);
        }
        for (int x = 0; x <= x_num; x++) { // Vertical Lines
            if (x % 8 == 0)
                gc.setLineWidth(sizeLineDefault);
            else
                gc.setLineWidth(sizeLineSmall);
            gc.strokeLine(x * oneX, 0, x * oneX, sizeY);
        }
        gc.setLineWidth(sizeLineCross);
        double startX = 9.5 * oneX;
        double offsetX = oneX * 40;
        double sizeX = oneX * 5;
        double startY = oneY * 29.5;
        double sizeY = oneY * 5;
        for (int i = 0; i < 4; i++) {
            gc.strokeLine(startX + offsetX * i, oneY * 32, startX + offsetX * i + sizeX, oneY * 32);
            gc.strokeLine((startX * 2 + offsetX * i * 2 + sizeX) / 2, startY, (startX * 2 + offsetX * i * 2 + sizeX) / 2, startY + sizeY);
        }
    }

    @Override
    public void setStyle(Styles style) {
        switch (style) {
            case Light:
                gc.setFill(Color.BLACK);
                break;
            case Dark:
                gc.setFill(Color.WHITESMOKE);
                break;
            default:
                Logs.out(LogsTypes.CRITICAL, "Style not found");
                throw new RuntimeException();
        }
    }
}
