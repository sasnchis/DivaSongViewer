package Graphics.CustomUI.TopChooser;

import Graphics.Patterns.Styles;
import Interfaces.Stylized;
import CustomExceptions.LogsTypes;
import Utility.Logs;
import javafx.geometry.Pos;
import javafx.scene.control.ToggleButton;

public class TopToggleButton extends ToggleButton implements Stylized {

    public TopToggleButton(String s) {
        super(s);
        setAlignment(Pos.CENTER);
        setStyle();
        this.setMinSize(100, 30);
        this.setMaxSize(100, 30);

    }
}
