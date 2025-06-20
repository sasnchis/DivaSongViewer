package Graphics.Patterns;

import CustomExceptions.LogsTypes;
import Interfaces.Stylized;
import Utility.Logs;
import javafx.scene.control.Label;

public class StylizedLabel extends Label implements Stylized {
    private boolean isBold = false;

    public void setBold(boolean bold) {
        isBold = bold;
    }

    @Override
    public void setStyle(Styles style) {
        String css;
        switch (style) {
            case Light:
                if (isBold) css = this.getClass().getResource("/assets/css/label_light_bold.css").toExternalForm();
                else css = this.getClass().getResource("/assets/css/label_light.css").toExternalForm();
                break;
            case Dark:
                if (isBold) css = this.getClass().getResource("/assets/css/label_dark_bold.css").toExternalForm();
                else css = this.getClass().getResource("/assets/css/label_dark.css").toExternalForm();
                break;
            default:
                Logs.out(LogsTypes.CRITICAL, "Theme not found for " + getClass());
                throw new RuntimeException();
        }
        this.getStylesheets().clear();
        this.getStylesheets().setAll(css);
    }
}
