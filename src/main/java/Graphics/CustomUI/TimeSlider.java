package Graphics.CustomUI;

import Interfaces.Resizeable;
import Objects.PVScript.ScriptTime;
import javafx.beans.value.ChangeListener;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.TextAlignment;

public class TimeSlider extends AnchorPane implements Resizeable {
    private final Slider slider;
    private final Label zeroTime;
    private final Label currentTimeText;
    private final Label endTimeText;

    private long currentTime = 0;
    private long endTime;

    private double textSize = 30.0;

    private final ChangeListener<? super Number> listener = (obs, old, newValue) -> {
        currentTime = newValue.longValue();
        setCurrentTimeText();
    };

    public TimeSlider() {
        slider = new Slider();
        zeroTime = new Label("00:00");
        currentTimeText = new Label();
        endTimeText = new Label();
        slider.setMin(0);
        setEnd(0);
        setItems();
    }

    public TimeSlider(long endTime) {
        slider = new Slider();
        zeroTime = new Label("00:00");
        currentTimeText = new Label();
        endTimeText = new Label();
        slider.setMin(0);

        zeroTime.setTextAlignment(TextAlignment.LEFT);
        currentTimeText.setTextAlignment(TextAlignment.CENTER);
        endTimeText.setTextAlignment(TextAlignment.RIGHT);
        setEnd(endTime);
        setItems();
    }

    private void setItems() {
        getChildren().setAll(zeroTime, currentTimeText, endTimeText, slider);
        AnchorPane.setTopAnchor(currentTimeText, 20.0);
        slider.valueProperty().addListener(listener);
    }

    @Override
    public void setSize(double x, double y) {
        this.setMaxSize(x, y);
        this.setMinSize(x, y);
        slider.setMinSize(x-textSize*2, y);
        slider.setMaxSize(x-textSize*2, y);

        zeroTime.setMinSize(textSize, y);
        zeroTime.setMaxSize(textSize, y);
        currentTimeText.setMinSize(textSize*3, y);
        currentTimeText.setMaxSize(textSize*3, y);
        endTimeText.setMinSize(textSize, y);
        endTimeText.setMaxSize(textSize, y);

        AnchorPane.setLeftAnchor(zeroTime, 0.0);

        AnchorPane.setLeftAnchor(slider, textSize);
        AnchorPane.setLeftAnchor(currentTimeText, slider.getMaxWidth()/2-textSize);

        AnchorPane.setRightAnchor(endTimeText, 0.0);
    }

    public void setEnd(long time) {
        endTime = time;
        slider.setMax(time);

        endTimeText.setText(new ScriptTime(endTime).getMinSec());
    }

    public void setTime(long time) {
        currentTime = 0;
        addTime(time);
    }

    public void addTime(long time) {
        currentTime += time;
        setCurrentTimeText();
        try {
            slider.valueProperty().removeListener(listener);
        } catch (Exception ignored) {ignored.printStackTrace();}
        slider.setValue(currentTime);
        slider.valueProperty().addListener(listener);
    }

    private void setCurrentTimeText() {
        currentTimeText.setText(new ScriptTime(currentTime).toString());
    }

    public void onChange(ChangeListener<? super Number> listener) {
        slider.valueProperty().addListener(listener);
    }
}
