package Apps.HotkeysForApps;

import javafx.scene.input.KeyCode;

public class HotKey {
    public boolean CTRL = false;
    public boolean SHIFT = false;
    public boolean ALT = false;
    public KeyCode key;

    public HotKey(KeyCode key) throws IncorrectHotKey {
        if (key.isFunctionKey() || key.isLetterKey() || key.isDigitKey())
            this.key = key;
        else
            throw new IncorrectHotKey(key);
    }

    @Override
    public String toString() {
        return (CTRL ? "CTRL+" : "") + (SHIFT ? "SHIFT+" : "") + (ALT ? "ALT+" : "") + key.getName();
    }
}
