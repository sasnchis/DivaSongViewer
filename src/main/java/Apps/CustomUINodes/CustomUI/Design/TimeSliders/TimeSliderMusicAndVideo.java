package Apps.CustomUINodes.CustomUI.Design.TimeSliders;

import LogicAndObjects.Objects.PVScript.ScriptTime;
import javafx.application.Platform;
import javafx.scene.layout.AnchorPane;

public class TimeSliderMusicAndVideo extends TimeSlider{
    public TimeSliderMusicAndVideo(long endTime) {
        super(endTime);
    }

    @Override
    protected void setItems() {
        getChildren().setAll(currentTimeText, endTimeText, slider);
    }

    @Override
    public void setSize(double x, double y) {
        this.setMaxSize(x, y);
        this.setMinSize(x, y);
        slider.setMinSize(x - textSize * 2, y);
        slider.setMaxSize(x - textSize * 2, y);

        currentTimeText.setMinSize(textSize, y);
        currentTimeText.setMaxSize(textSize, y);

        endTimeText.setMinSize(textSize, y);
        endTimeText.setMaxSize(textSize, y);

        AnchorPane.setLeftAnchor(currentTimeText, 0.0);

        AnchorPane.setLeftAnchor(slider, textSize);
        AnchorPane.setRightAnchor(endTimeText, 0.0);
    }

    @Override
    protected void setCurrentTimeText() {
        currentTimeText.setText(new ScriptTime(currentTime.longValue()).getMinSec());
    }

    public void setEndTimeDirectly(long time) {
        endTimeText.setText(new ScriptTime(time).getMinSec());
    }

    public void setCurrentTimeDirectly(long time) {
        Platform.runLater(() -> currentTimeText.setText(new ScriptTime(time).getMinSec()));

    }

    public long getEndTime() {
        return endTime;
    }
}
