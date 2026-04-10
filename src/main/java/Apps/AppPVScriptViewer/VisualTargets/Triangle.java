package Apps.AppPVScriptViewer.VisualTargets;

import LogicAndObjects.Objects.PVScript.Targets.TargetType;

public class Triangle extends DivaTarget {
    public Triangle(double posX, double posY, double angle, double distance, double amplitude, double frequency) {
        super(posX, posY, angle, distance, amplitude, frequency);
        this.type = TargetType.Triangle;
        setImages();
    }

    public Triangle(double posX, double posY, double angle, double distance, double amplitude, double frequency, boolean sync) {
        super(posX, posY, angle, distance, amplitude, frequency, sync);
        this.type = TargetType.Triangle;
        setImages();
    }
}
