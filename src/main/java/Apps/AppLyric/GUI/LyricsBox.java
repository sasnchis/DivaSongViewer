package Apps.AppLyric.GUI;

import LogicAndObjects.Interfaces.Resizeable;
import LogicAndObjects.Objects.PVScript.ScriptTime;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;

import java.util.concurrent.atomic.AtomicInteger;

import static Apps.AppLyric.GUI.LyricApp.lyricBoxes;


public class LyricsBox extends HBox implements Resizeable {

    private final TextField lyricsNumber = new TextField();
    private final TextField lyricsTime = new TextField();
    private final LyricText lyricsFirst;
    private LyricText lyricsSecond;

    private final AtomicInteger pos = new AtomicInteger();
    private ScriptTime scriptTime;


    public LyricsBox(int positionInArray, int pos, ScriptTime time, String firstColumn, String secondColumn) {
        this.pos.set(pos);
        this.scriptTime = time;

        lyricsNumber.setAlignment(Pos.CENTER);
        updatePos();
        updateTime();
        lyricsTime.setAlignment(Pos.CENTER);

        lyricsFirst = new LyricText(positionInArray, firstColumn, 1);
        if (secondColumn != null)
            lyricsSecond = new LyricText(positionInArray, secondColumn, 2);

        getChildren().addAll(lyricsNumber, lyricsTime, lyricsFirst);

        if (secondColumn != null)
            getChildren().add(lyricsSecond);

        this.setId("lyric_box");
        // Listeners for number value
        lyricsNumber.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue.isEmpty()) return;
            try {
                this.pos.set(Integer.parseInt(newValue));
            } catch (Exception ignored) {
            }
            updatePos();
        });
        lyricsNumber.focusedProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue)
                updatePos();
        });
        // Listener for time value
        lyricsTime.setOnKeyPressed(ke -> {
            if (lyricsTime.isFocused())
                if (ke.getCode() == KeyCode.ENTER)
                    updateTime();
        });

        lyricsTime.focusedProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue)
                updateTime();
        });


    }

    @Override
    public void setSize(double width, double height) {
        setMinSize(width, height);
        setMaxSize(width, height);
        lyricsNumber.setMinSize(35, height);
        lyricsNumber.setMaxSize(35, height);

        lyricsTime.setMinSize(95, height);
        lyricsTime.setMaxSize(95, height);


        double setWidth;
        if (lyricsSecond != null)
            setWidth = (width - lyricsNumber.getMinWidth() - lyricsTime.getMinWidth()) / 2 - 10;
        else
            setWidth = width;

        lyricsFirst.setMinSize(setWidth, height);
        lyricsFirst.setMaxSize(setWidth, height);

        if (lyricsSecond != null) {
            lyricsSecond.setMinSize(setWidth, height);
            lyricsSecond.setMaxSize(setWidth, height);
        }
    }

    public String getFirstText() {
        return lyricsFirst.getText();
    }

    public String getSecondText() {
        if (lyricsSecond != null)
            return lyricsSecond.getText();
        return "";
    }

    public int getPos() {
        return pos.get();
    }

    private void updatePos() {
        lyricsNumber.setText(pos.toString());
        LyricApp.checkCorrectPositionAll();
    }

    private void updateTime() {
        try {
            ScriptTime st = ScriptTime.parseStringToNano(lyricsTime.getText());
            if (st.getNano() > 0)
                this.scriptTime = st;
        } catch (Exception ignored) {
        }
        lyricsTime.setText(scriptTime.toString());
        LyricApp.checkCorrectTimeAll();
        LyricApp.sortBoxesByTime(lyricBoxes);

    }

    public ScriptTime getScriptTime() {
        return scriptTime;
    }

    public void setPositionInArray(int positionInArray) {
        lyricsFirst.setPositionInArray(positionInArray);
        if (lyricsSecond != null)
            lyricsSecond.setPositionInArray(positionInArray);
    }

    public void setFirstText(String str) {
        lyricsFirst.setText(str);
    }

    public void setSecondText(String str) {
        if (lyricsSecond != null)
            lyricsSecond.setText(str);
    }

    public boolean setScrollsPolicy() {
        try {
            ScrollPane scrollTest = (ScrollPane) lyricsFirst.lookup(".scroll-pane");
            if (scrollTest != null)
                scrollTest.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            if (lyricsSecond != null) {
                ScrollPane scrollTest2 = (ScrollPane) lyricsSecond.lookup(".scroll-pane");
                if (scrollTest2 != null)
                    scrollTest2.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }
}
