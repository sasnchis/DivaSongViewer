package Graphics.Apps.Console;


import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;

import java.util.Objects;

import static Graphics.Apps.Console.GUIUtils.runSafe;

public class Console extends BorderPane implements Stylized {
    protected final TextArea textArea = new TextArea();

    public Console() {
        textArea.setEditable(false);
        setCenter(textArea);
        setStyle();
    }

    public void clear() {
        runSafe(() -> textArea.clear());
    }

    public void print(final String text) {
        Objects.requireNonNull(text, "text");
        runSafe(() -> textArea.appendText(text));
    }

    public void println(final String text) {
        Objects.requireNonNull(text, "text");
        runSafe(() -> textArea.appendText(text + System.lineSeparator()));
    }

    public void println() {
        runSafe(() -> textArea.appendText(System.lineSeparator()));
    }

}