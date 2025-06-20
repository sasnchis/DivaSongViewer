package Graphics.ScriptShowing.Util;

import javafx.scene.layout.AnchorPane;

public class ScriptTimeShowing {
    private final long time;
    private final AnchorPane display;

    public ScriptTimeShowing(long time, AnchorPane display) {
        this.time = time;
        this.display = display;
    }

    public long getTime() {
        return time;
    }

    public AnchorPane getDisplay() {
        return display;
    }
}
