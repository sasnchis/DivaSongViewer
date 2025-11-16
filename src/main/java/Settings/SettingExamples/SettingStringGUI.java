package Settings.SettingExamples;

import Interfaces.Stylized;
import Settings.ProgramSettings;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

public class SettingStringGUI extends SettingBaseGUI  {
    protected final Label name;
    protected final TextField text;
    public SettingStringGUI(ProgramSettings setting, String name) {
        super(setting);
        this.name = new Label(name);
        text = new TextField(setting.get());
        text.setEditable(true);
        base.getChildren().addAll(this.name, text);
    }

    @Override
    public void init(double x, double y) {
        super.init(x, y);
        setSize(x, y);
        setGeometry();
    }

    @Override
    public void setSize(double x, double y) {
        super.setSize(x, y);
        Text widthCalculate = new Text(name.getText());
        widthCalculate.setFont(name.getFont());
        name.setMinSize(offset, y);
        name.setMaxSize(offset, y);
        text.setMinSize(x-offset-7.5 ,y);
        text.setMaxSize(x-offset-7.5, y);
    }

    @Override
    public void setGeometry() {
        AnchorPane.setTopAnchor(name, 0.0);
        AnchorPane.setLeftAnchor(name, 0.0);
        AnchorPane.setTopAnchor(text, 0.0);
        Text widthCalculate = new Text(name.getText());
        widthCalculate.setFont(name.getFont());
        AnchorPane.setLeftAnchor(text, offset);
    }
}
