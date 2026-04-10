package Apps.AppPVScriptViewer.VisualTargets;

import LogicAndObjects.Objects.PVScript.Targets.TargetType;

public class TriangleHold extends Triangle {
    public TriangleHold(double posX, double posY, double angle, double distance, double amplitude, double frequency) {
        super(posX, posY, angle, distance, amplitude, frequency);
        type = TargetType.TriangleHold;
    }

    public TriangleHold(double posX, double posY, double angle, double distance, double amplitude, double frequency, boolean sync) {
        super(posX, posY, angle, distance, amplitude, frequency, sync);
        type = TargetType.TriangleHold;
    }
}
