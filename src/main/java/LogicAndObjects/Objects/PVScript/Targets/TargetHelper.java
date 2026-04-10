package LogicAndObjects.Objects.PVScript.Targets;

import Apps.AppPVScriptViewer.VisualTargets.*;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVCommand;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVCommandType;

public class TargetHelper {
    public static DivaTarget get(PVCommand command) {
        if (command.Type != PVCommandType.Target) return null;
        double posX = (double) command.param[1] / 500;
        double posY = (double) command.param[2] / 500;
        double angle = (double) command.param[3] / 1000;
        double distance = (double) command.param[4] / 1000;
        double amplitude = (double) command.param[5];
        double frequency = (double) command.param[6];
        try {
            switch (TargetType.get((int) command.param[0])) {
                case Triangle:
                    return new Triangle(posX, posY, angle, distance, amplitude, frequency);
                case Square:
                    return new Square(posX, posY, angle, distance, amplitude, frequency);
                case Cross:
                    return new Cross(posX, posY, angle, distance, amplitude, frequency);
                case Circle:
                    return new Circle(posX, posY, angle, distance, amplitude, frequency);
                case SlideL:
                    return new Slide_L(posX, posY, angle, distance, amplitude, frequency);
                case SlideR:
                    return new Slide_R(posX, posY, angle, distance, amplitude, frequency);
                case SlideChainL:
                    return new SlideChainL(posX, posY, angle, distance, amplitude, frequency);
                case SlideChainR:
                    return new SlideChainR(posX, posY, angle, distance, amplitude, frequency);
                case TriangleHold:
                    DivaTarget triangle = new Triangle(posX, posY, angle, distance, amplitude, frequency);
                    triangle.setHold();
                    return triangle;
                case SquareHold:
                    DivaTarget square = new Square(posX, posY, angle, distance, amplitude, frequency);
                    square.setHold();
                    return square;
                case CrossHold:
                    DivaTarget cross = new Cross(posX, posY, angle, distance, amplitude, frequency);
                    cross.setHold();
                    return cross;
                case CircleHold:
                    DivaTarget circle = new Circle(posX, posY, angle, distance, amplitude, frequency);
                    circle.setHold();
                    return circle;
                case TriangleChance:
                    return new Triangle(posX, posY, angle, distance, amplitude, frequency);
                case SquareChance:
                    return new Square(posX, posY, angle, distance, amplitude, frequency);
                case CrossChance:
                    return new Cross(posX, posY, angle, distance, amplitude, frequency);
                case CircleChance:
                    return new Circle(posX, posY, angle, distance, amplitude, frequency);
                default:
                    return null;
            }
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }
}
