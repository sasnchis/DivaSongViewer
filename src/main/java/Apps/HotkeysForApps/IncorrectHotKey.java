package Apps.HotkeysForApps;

import javafx.scene.input.KeyCode;

public class IncorrectHotKey extends Exception {
    private final KeyCode keyCode;

    public IncorrectHotKey(KeyCode keyCode) {
        this.keyCode = keyCode;
    }

    public IncorrectHotKey(String message, KeyCode keyCode) {
        super(message);
        this.keyCode = keyCode;
    }



}
