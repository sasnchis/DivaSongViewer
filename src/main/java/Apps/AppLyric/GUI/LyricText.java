package Apps.AppLyric.GUI;

import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class LyricText extends TextArea {
    private int positionInArray;
    // FOR PASTE
    private final byte col;
    private boolean pasteHotkeyTriggered = false;

    // Constructor
    public LyricText(int positionInArray, String s, int col) {
        this.positionInArray = positionInArray;
        this.col = (byte) col;
        setText(s);
        setPromptText("Enter text...");

        textProperty().addListener( (obs, oldValue, newValue) -> {
            setId();
            if (pasteHotkeyTriggered) {
                pasteHotkeyTriggered = false;
                LyricApp.fillColumn(positionInArray, this.col, newValue);
            }
        });

        addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
            if (!this.isFocused()) return;
            if (keyEvent.getCode() == KeyCode.ENTER) {
                LyricApp.addLine(this.positionInArray);
            }
            if (
                    (keyEvent.isControlDown() && keyEvent.getCode() == KeyCode.V) ||
                            (keyEvent.isMetaDown() && keyEvent.getCode() == KeyCode.V) ||
                            (keyEvent.getCode() == KeyCode.PASTE)
            ) {
               pasteHotkeyTriggered = true;
            }
            if (keyEvent.isControlDown() && keyEvent.getCode() == KeyCode.BACK_SPACE) {
                LyricApp.removeLine(positionInArray);
            }
        });
        setId();
    }

    protected void setId() {
        if (getText().isEmpty())
            setId("lyric_field_empty");
        else
            setId("lyric_field");
    }

    public void setPositionInArray(int positionInArray) {
        this.positionInArray = positionInArray;
    }
}
