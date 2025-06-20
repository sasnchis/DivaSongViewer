package Graphics.Helpers;


import Graphics.CustomUI.Design.MyBackgrounds;
import Graphics.Patterns.Styles;
import javafx.scene.layout.Background;

public class StyleHelper {

    public static Background getBackground(Styles style) {
        switch (style) {
            case Light:
                return MyBackgrounds.backWhite;
            case Dark:
                return MyBackgrounds.backGray;
            default:
                throw new RuntimeException();
        }
    }


}
