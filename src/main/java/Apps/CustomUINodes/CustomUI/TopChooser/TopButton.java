package Apps.CustomUINodes.CustomUI.TopChooser;

import Apps.CustomUINodes.Patterns.Styles;
import LogicAndObjects.Interfaces.Stylized;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import javafx.geometry.Pos;
import javafx.scene.control.Button;

public class TopButton extends Button implements Stylized {

    public TopButton(String s) {
        super(s);
        setAlignment(Pos.CENTER);
        setStyle();
        this.setMinSize(100, 30);
        this.setMaxSize(100, 30);

    }

    @Override
    public void setStyle(Styles style) {
        String css;
        switch (style) {
            case Light:
                css = this.getClass().getResource("/assets/css/button_top_light.css").toExternalForm();
                break;
            case Dark:
                css = this.getClass().getResource("/assets/css/button_top_dark.css").toExternalForm();
                break;
            default:
                LogWorker.out(LogLevel.CRASH, LogType.GENERAL, getClass(), "Theme not found.");
                throw new RuntimeException();
        }
        this.getStylesheets().setAll(css);
    }
}
