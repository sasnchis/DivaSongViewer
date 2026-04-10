package Apps.AppPVScriptViewer.VisualTargets;

import Apps.AppPVScriptViewer.TargetImages;
import LogicAndObjects.Objects.PVScript.Targets.Target;
import LogicAndObjects.Objects.PVScript.Targets.TargetType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;


abstract public class DivaTarget extends Target {
    protected LineArrow line = new LineArrow(75, 75);
    protected boolean isHold = false;
    protected double sizeFly = 40;
    protected double sizeTarget = 50;
    protected Image noteFlyImage;
    protected Image noteFlySyncImage;
    protected Image targetImage;
    protected Image targetSyncImage;

    public double[] endPoint = new double[1];

    private double[] distAngleRatio = {-1, -1};


    /**
     * @param posX      position X of note
     * @param posY      position Y of note
     * @param angle     note fly from
     * @param distance  note fly from
     * @param amplitude sin note fly from
     * @param frequency sin note fly from
     */
    public DivaTarget(double posX, double posY, double angle, double distance, double amplitude, double frequency) {
        super(posX, posY, angle, distance, amplitude, frequency);
        setImages();
    }

    /**
     * I don't know, its may be not need
     */
    public DivaTarget(double posX, double posY, double angle, double distance, double amplitude, double frequency, boolean sync) {
        super(posX, posY, angle, distance, amplitude, frequency, sync);
        setImages();
    }

    /**
     * Init images
     */
    public void setImages() {
        noteFlyImage = TargetImages.getAppearByType(type, false, false);
        noteFlySyncImage = TargetImages.getAppearByType(type, true, false);
        targetImage = TargetImages.getTargetByType(type, false);
        targetSyncImage = TargetImages.getTargetByType(type, true);
    }

    /**
     * @return X and Y start points with offset
     */
    public double[] getStartPoints() {
        return new double[]{posX, posY};
    }

    /**
     * Calculate where note appears
     *
     * @return X and Y end points
     */
    public double[] mathEndPoints() {
        if (endPoint.length != 1) return endPoint;
        double angle = Math.toRadians(this.angle - 90);
        double[] startPoints = getStartPoints();
        double X_end = startPoints[0] + distance * 2 * Math.cos(angle);
        double Y_end = startPoints[1] + distance * 2 * Math.sin(angle);
        endPoint = new double[]{X_end, Y_end};
        return endPoint;
    }

    /**
     * @param tRatio current Time of note
     *               between 0 and 1
     * @return current position on line with angle
     */
    public double[] mathGetCurrentPoints(double tRatio) {
        tRatio = 1 - tRatio;
        // if Distance = 0, note will appear on target appear
        double[] startPoints = getStartPoints();
        if (endPoint.length == 1) mathEndPoints();
        if (distance == 0) return new double[]{startPoints[0], startPoints[1]};
        double[] current = new double[2];
        current[0] = startPoints[0] + tRatio * (endPoint[0] - startPoints[0]);
        current[1] = startPoints[1] + tRatio * (endPoint[1] - startPoints[1]);
        return current;
    }

    /**
     * @param tRatio current Time of note
     *               between 0 and 1
     * @return current position with frequency and amplitude
     */
    public double[] mathFreqNote(double tRatio) {
        double[] curPos = mathGetCurrentPoints(tRatio);
        if (frequency == 0 || amplitude == 0) return curPos;
        double ampl = amplitude / 20; // just for same with diva
        double freq = frequency * Math.PI * (-1); // (-1) just for same with diva
        double angle = Math.toRadians(this.angle); // 90 degress will calculates in mathEndPoints
        // Optimizer
        if (distAngleRatio[0] == -1) {
            distAngleRatio[0] = ampl * Math.cos(angle);
            distAngleRatio[1] = ampl * Math.sin(angle);
        }
        double X_sin = Math.sin(freq * tRatio) * distAngleRatio[0];
        double Y_sin = Math.sin(freq * tRatio) * distAngleRatio[1];
        return new double[]{curPos[0] + X_sin, curPos[1] + Y_sin};
    }

    /**
     * Calculates and set rotate for LineArrow
     *
     * @param t koef between 0 and 1 for angle,
     *          Show what close note to end
     */
    public void setLineRotate(double t) {
        double angle = t;
        angle = angle < 0 ? 0 : angle;
        angle *= 360;
        line.rotateSet(angle);
    }

    /**
     * Draw target note (N_) on Canvas
     *
     * @param gc from main class, where we draw
     */
    public void drawNote(GraphicsContext gc) {
        if (sync)
            gc.drawImage(targetSyncImage, posX, posY, sizeTarget, sizeTarget);
        else
            gc.drawImage(targetImage, posX, posY, sizeTarget, sizeTarget);
    }

    /**
     * Draw fly note on Canvas
     * Current pos calculate by mathGetCurrentPoints
     *
     * @param gc     from main class, where we draw
     * @param tRatio current Time of note
     *               between 0 and 1
     */
    public void drawFly(GraphicsContext gc, double tRatio) {
        double[] curPos = mathFreqNote(tRatio);
        if (sync)
            gc.drawImage(noteFlySyncImage, curPos[0] + 5, curPos[1] + 5, sizeFly, sizeFly);
        else
            gc.drawImage(noteFlyImage, curPos[0] + 5, curPos[1] + 5, sizeFly, sizeFly);
    }

    /**
     * Rotate arrow can be realized by transforms
     * and can be only for Node.
     * Can't transform javafx Image.
     */
    public LineArrow drawArrow() {
        if (type == TargetType.SlideChainL || type == TargetType.SlideChainR) return null;
        AnchorPane.setLeftAnchor(line, posX - 12.5);
        AnchorPane.setTopAnchor(line, posY - 10);
        return line;
    }

    /**
     * Set hold note
     */
    public void setHold() {
        isHold = true;
    }

    /**
     * TESTS
     * just do line for note fly from
     */
    public void testLineFrom(GraphicsContext gc, Color color) {
        double[] maths = mathEndPoints();
        gc.setLineWidth(3.0);
        gc.setStroke(color);
        gc.strokeLine(getPosX() + 30, getPosY(), maths[0] + 30, maths[1]);
    }

    @Override
    public String toString() {
        return "DivaTarget{" +
                "type=" + type +
                ", posX=" + posX +
                ", posY=" + posY +
                ", angle=" + angle +
                ", distance=" + distance +
                ", amplitude=" + amplitude +
                ", frequency=" + frequency +
                ", sync=" + sync +
                '}';
    }
}
