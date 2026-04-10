package Apps.AppSettings.SettingExamples;

import Apps.AppSettings.ProgramSettings;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

public class SettingFileChooser extends SettingStringGUI {
    private final Button fileChoose = new Button("...");
    public SettingFileChooser(ProgramSettings setting, String name) {
        super(setting, name);
        fileChoose.setOnAction((e) -> setting.create());
        base.getChildren().add(fileChoose);
    }


    @Override
    public void setSize(double x, double y) {
        super.setSize(x, y);
        Text widthCalculate = new Text(name.getText());
        widthCalculate.setFont(name.getFont());
        fileChoose.setMinSize(25, y);
        fileChoose.setMaxSize(25, y);
        name.setMinSize(offset, y);
        name.setMaxSize(offset, y);
        text.setMinSize(x-offset-30 ,y);
        text.setMaxSize(x-offset-30, y);
    }

    @Override
    public void setGeometry() {
        AnchorPane.setTopAnchor(name, 0.0);
        AnchorPane.setLeftAnchor(name, 0.0);
        AnchorPane.setTopAnchor(text, 0.0);
        Text widthCalculate = new Text(name.getText());
        widthCalculate.setFont(name.getFont());
        AnchorPane.setLeftAnchor(text, offset);
        AnchorPane.setTopAnchor(fileChoose, 0.0);
        AnchorPane.setRightAnchor(fileChoose, 2.5);
    }
}
