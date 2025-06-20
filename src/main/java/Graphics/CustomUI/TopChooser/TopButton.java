package Graphics.CustomUI.TopChooser;

import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import Utility.Logs;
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
                Logs.out(LogsTypes.CRITICAL, "Theme not found for " + getClass());
                throw new RuntimeException();
        }
        this.getStylesheets().setAll(css);
    }
}
