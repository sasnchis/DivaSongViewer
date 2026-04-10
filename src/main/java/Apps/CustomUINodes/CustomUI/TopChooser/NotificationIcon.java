package Apps.CustomUINodes.CustomUI.TopChooser;


import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

public class NotificationIcon extends AnchorPane {
    private double scaleX = 1.25;
    private double scaleY = 1.25;
    private final Canvas canvas = new Canvas();
    private final GraphicsContext gc = canvas.getGraphicsContext2D();

    private Thread blink;

    public NotificationIcon() {
        this(1.0);
    }

    public NotificationIcon(double additionalScale) {
        this.scaleX *= additionalScale;
        this.scaleY *= additionalScale;
        this.setWidth(30);
        this.setHeight(30);
        canvas.setHeight(30 * scaleY);
        canvas.setWidth(30 * scaleX);
        gc.setFill(Color.GRAY);
        gc.setStroke(Color.WHITESMOKE);
        doBell();
        this.getChildren().add(canvas);
    }

    private void canvasClear() {
        gc.setFill(Color.GRAY);
        gc.fillRect(0, 0, 30 * scaleX, 30 * scaleY);
    }

    private void doBell() {
        gc.setLineWidth(1);
        gc.strokeOval(14.75 * scaleX, 2.5 * scaleY, 5 * scaleX, 5 * scaleY);
        gc.strokeArc(12.25 * scaleX, 7.5 * scaleY, 10 * scaleX, 10 * scaleY, 0, 180, ArcType.OPEN);
        gc.strokeLine(12.25 * scaleX, 12.675 * scaleY, 12.25 * scaleX, 17 * scaleY);
        gc.strokeLine(22.25 * scaleX, 12.675 * scaleY, 22.25 * scaleX, 17 * scaleY);
        gc.strokeArc(22.25 * scaleX, 16.125 * scaleY, 2 * scaleX, 2 * scaleY, -180, 90, ArcType.OPEN);
        gc.strokeArc(10.25 * scaleX, 16.125 * scaleY, 2 * scaleX, 2 * scaleY, -90, 90, ArcType.OPEN);
        gc.strokeArc(21.675 * scaleX, 18 * scaleY, 2 * scaleX, 2 * scaleY, 270, 150, ArcType.OPEN);
        gc.strokeArc(10.875 * scaleX, 18 * scaleY, 2 * scaleX, 2 * scaleY, 120, 150, ArcType.OPEN);
        gc.strokeLine(12 * scaleX, 20 * scaleY, 22.75 * scaleX, 20 * scaleY);
        gc.strokeArc(15.25 * scaleX, 18 * scaleY, 4 * scaleX, 4 * scaleY, 180, 180, ArcType.OPEN);
    }

    private void circleNotification() {
        gc.fillOval(19 * scaleX, 3 * scaleY, 6.25 * scaleX, 6.25 * scaleY);
    }

    public void warningCircle() {
        gc.setFill(Color.YELLOW);
        gc.setStroke(Color.WHITESMOKE);
        gc.setLineWidth(0);
        circleNotification();
    }

    public void criticalCircle() {
        gc.setFill(Color.RED);
        gc.setStroke(Color.WHITESMOKE);
        gc.setLineWidth(0);
        circleNotification();
    }

    public void breakBlinking() {
        System.out.println("Status = " + blink != null);
        if (blink != null)
            System.out.println("Status = " + blink.isAlive());
        if (blink != null && blink.isAlive()) {
            System.out.println("Try to interrupt");
            blink.interrupt();
        }
        try {
            Thread.sleep(3000);
        } catch (Exception ignored) {
        }
    }


    // CAUSE ERRORS WITH SYNC
    public void warningBlinkNotification() {
        breakBlinking();
        blink = new Thread(() -> {
            while (true) {
                canvasClear();
                doBell();
                try {
                    Thread.sleep(1000);
                } catch (Exception ignored) {
                }
                warningCircle();
                try {
                    Thread.sleep(1000);
                } catch (Exception ignored) {
                }
            }
        });
        blink.start();

    }

    // CAUSE ERRORS WITH SYNC
    public void criticalBlinkNotification() {
        breakBlinking();
        blink = new Thread(() -> {
            while (true) {
                canvasClear();
                doBell();
                try {
                    Thread.sleep(1000);
                } catch (Exception ignored) {
                }
                criticalCircle();
                try {
                    Thread.sleep(1000);
                } catch (Exception ignored) {
                }
            }
        });
        blink.start();
    }

}