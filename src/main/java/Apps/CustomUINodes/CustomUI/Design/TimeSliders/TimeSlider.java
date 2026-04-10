package Apps.CustomUINodes.CustomUI.Design.TimeSliders;

import LogicAndObjects.Interfaces.Resizeable;
import LogicAndObjects.Objects.PVScript.ScriptTime;
import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableLongValue;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.AnchorPane;

public abstract class TimeSlider extends AnchorPane {
    protected Slider slider;
    protected Label currentTimeText;
    protected Label endTimeText;

    protected SimpleDoubleProperty currentTime = new SimpleDoubleProperty(0);
    protected long endTime;

    protected double textSize = 30.0;

    // AutoUpdate for label
    protected ChangeListener<? super Number> externalListener;

    public TimeSlider() {
        slider = new Slider();
        currentTimeText = new Label();
        endTimeText = new Label();
        slider.setMin(0);
        setEnd(0);
        setItems();
    }

    public TimeSlider(long endTime) {
        this.endTime = endTime;
        slider = new Slider();
        currentTimeText = new Label();
        endTimeText = new Label();
        slider.setMin(0);
        setEnd(endTime);
        setItems();
    }

    protected abstract void setItems();

    public void setEnd(long time) {
        endTime = time;
        slider.setMax(time);
        endTimeText.setText(new ScriptTime(endTime).getMinSec());
    }

    public void setTime(double time) {
        Platform.runLater(() -> {
            currentTime.set(time);
            setCurrentTimeText();
            try {
                if (externalListener != null)
                    slider.valueProperty().removeListener(externalListener);
                slider.setValue(currentTime.get());
                if (externalListener != null)
                    slider.valueProperty().addListener(externalListener);
            } catch (Exception ignored) {
                ignored.printStackTrace();
            }
        });
    }

    protected abstract void setCurrentTimeText();

    public double getCurrentTime() {
        return currentTime.get();
    }

    public void onChange(ChangeListener<? super Number> listener) {
        this.externalListener = listener;
        slider.valueProperty().addListener(externalListener);
    }

    public abstract void setSize(double width, double height);
}
