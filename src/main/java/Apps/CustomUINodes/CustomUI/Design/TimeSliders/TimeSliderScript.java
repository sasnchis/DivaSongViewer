package Apps.CustomUINodes.CustomUI.Design.TimeSliders;

import LogicAndObjects.Objects.PVScript.ScriptTime;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class TimeSliderScript extends TimeSlider {
    protected Label zeroTime;

    public TimeSliderScript() {
        super();
        zeroTime = new Label("00:00");
    }

    public TimeSliderScript(long endTime) {
        super(endTime);
        zeroTime = new Label("00:00");
    }

    @Override
    protected void setItems() {
        getChildren().setAll(zeroTime, currentTimeText, endTimeText, slider);
        AnchorPane.setTopAnchor(currentTimeText, 20.0);
    }

    @Override
    protected void setCurrentTimeText() {
        currentTimeText.setText(new ScriptTime(currentTime.longValue()).toString());
    }

    @Override
    public void setSize(double x, double y) {
        this.setMaxSize(x, y);
        this.setMinSize(x, y);
        slider.setMinSize(x - textSize * 2, y);
        slider.setMaxSize(x - textSize * 2, y);

        zeroTime.setMinSize(textSize, y);
        zeroTime.setMaxSize(textSize, y);
        currentTimeText.setMinSize(textSize * 3, y);
        currentTimeText.setMaxSize(textSize * 3, y);
        endTimeText.setMinSize(textSize, y);
        endTimeText.setMaxSize(textSize, y);

        AnchorPane.setLeftAnchor(zeroTime, 0.0);

        AnchorPane.setLeftAnchor(slider, textSize);
        AnchorPane.setLeftAnchor(currentTimeText, slider.getMaxWidth() / 2 - textSize);

        AnchorPane.setRightAnchor(endTimeText, 0.0);
    }
}
