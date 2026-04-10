package Apps.AppLyric.GUI;

import javafx.scene.control.Tooltip;
import javafx.util.Duration;

public class LyricTooltips {
    protected static Tooltip errorPositionTooltip;
    protected static Tooltip errorTimeTooltip;

    public static void init() {
        errorPositionTooltip = new Tooltip("Incorrect position number:\nDifferent text, but same position.");
        errorPositionTooltip.setShowDelay(new Duration(2));
        errorTimeTooltip = new Tooltip("Incorrect time:\nIncorrect time - its same with another or less 10 ms.");
        errorTimeTooltip.setShowDelay(new Duration(2));
    }
}
