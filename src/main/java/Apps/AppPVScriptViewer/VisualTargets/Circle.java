package Apps.AppPVScriptViewer.VisualTargets;

import LogicAndObjects.Objects.PVScript.Targets.TargetType;

public class Circle extends DivaTarget{
    public Circle(double posX, double posY, double angle, double distance, double amplitude, double frequency) {
        super(posX, posY, angle, distance, amplitude, frequency);
        this.type = TargetType.Circle;
        setImages();
    }

    public Circle(double posX, double posY, double angle, double distance, double amplitude, double frequency, boolean sync) {
        super(posX, posY, angle, distance, amplitude, frequency, sync);
        this.type = TargetType.Circle;
        setImages();
    }
}
