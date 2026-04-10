package Apps.AppPVScriptViewer.VisualTargets;

import LogicAndObjects.Objects.PVScript.Targets.TargetType;

public class Slide_R extends DivaTarget {
    public Slide_R(double posX, double posY, double angle, double distance, double amplitude, double frequency) {
        super(posX, posY, angle, distance, amplitude, frequency);
        this.type = TargetType.SlideR;
        setImages();
    }

    public Slide_R(double posX, double posY, double angle, double distance, double amplitude, double frequency, boolean sync) {
        super(posX, posY, angle, distance, amplitude, frequency, sync);
        this.type = TargetType.SlideR;
        setImages();
    }
}
