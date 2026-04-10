package Apps.AppSettings.SettingExamples;

import LogicAndObjects.Interfaces.Stylized;
import Apps.AppSettings.ProgramSettings;
import javafx.scene.layout.AnchorPane;

public abstract class SettingBaseGUI extends SettingBase implements Stylized {
    protected final AnchorPane base = new AnchorPane();
    protected double offset = 0;

    public SettingBaseGUI(ProgramSettings setting) {
        super(setting);
    }

    public void init(double x, double y) {
        setStyle();
    }

    public void setPosition(double x, double y) {
        AnchorPane.setLeftAnchor(base, x);
        AnchorPane.setTopAnchor(base, y);
    }

    public void setSize(double x, double y) {
        base.setMinSize(x, y);
        base.setMaxSize(x, y);
    }

    public abstract void setGeometry();

    public AnchorPane getBase() {
        return base;
    }

    @Override
    public void set(String pathToCss) {
        base.getStylesheets().clear();
        base.getStylesheets().setAll(pathToCss);
    }

    public void setOffset(double to) {
        offset = to;
    }
}
