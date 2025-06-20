package Graphics.ScriptShowing.VisualTargets;


import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;


public class LineArrow extends Canvas {
    private Rotate rotate;

    public LineArrow(double width, double height) {
        this.setHeight(width);
        this.setWidth(height);
        GraphicsContext gc = getGraphicsContext2D();

//        gc.setLineWidth(5);
        gc.setStroke(Color.BLACK);
        gc.setFill(Color.WHITE);
        gc.setLineWidth(2);

        double[] posX = {width*0.425-1, width/2-1, width*0.575-1};
        double[] posY = {height*0.2, 0 ,height*0.2+1};
        gc.strokePolygon(posX, posY, 3);
        gc.strokeRect(width*0.5-4, height*0.2+1, 6, height*0.3+1);
        gc.fillRect(width*0.5-3, height*0.2+1, 4, height*0.3+1);
//        gc.setStroke(Color.WHITE);
//        gc.strokeLine(width*0.5-4, height*0.2+7, width*0.5+2, height*0.2+1);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2.5);
        gc.strokeLine(width*0.5-1, height*0.4, width*0.5-1, height*0.15);
    }


    private void init() {
        rotate = new Rotate();
        rotate.setPivotX(getWidth()/2-1);
        rotate.setPivotY(getHeight()/2-1);

        this.getTransforms().setAll(rotate);
    }

    public double getAngle() {
        if (rotate == null) return 0;
        else return rotate.getAngle();
    }

    public void rotateSet(double toSet) {
        if (rotate == null) init();
        rotate.setAngle(toSet);

    }
    public void rotateAdd(double toAdd) {
        if (rotate == null) init();
        rotate.setAngle(rotate.getAngle()+toAdd);
    }

    public void setScale(double needX, double needY) {
        setScaleX(needX/getWidth());
        setScaleY(needY/getHeight());
    }
}