package Apps.AppVideoPlayer;

import Apps.CustomUINodes.CustomUI.Design.TimeSliders.TimeSliderMusicAndVideo;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.HBox;


public class MediaBar extends HBox {
    private final ToggleButton button;
    private final TimeSliderMusicAndVideo timeSlider;

    public MediaBar() {
        button = new ToggleButton("||");
        timeSlider = new TimeSliderMusicAndVideo(0);
        this.getChildren().addAll(button, timeSlider);
        setId("mediaBar");
        setSpacing(1);
    }

    public void setEndTime(long endTime) {
        timeSlider.setEnd(endTime);
    }

    public void initPauseButton(EventHandler<ActionEvent> e) {
        button.setOnAction(e);
    }

    public void initTimeSliderMoving(ChangeListener<? super Number> e) {
        timeSlider.onChange(e);
    }

    public double getCurrentTime() {
        return timeSlider.getCurrentTime();
    }

    public boolean getButtonStatus() {
        return button.isSelected();
    }

    public void setButtonText(String s) {
        button.setText(s);
    }

    public void updateTime(double timeStamp) {
        timeSlider.setTime(timeStamp);
    }

    public void setSize(double width, double height) {
        System.out.println("Test Size mediabar" + width +" " + height);
        height = 30;
        this.setMaxSize(width, height);
        this.setMinSize(width, height);
        timeSlider.setSize(width-30, height);
    }
}
