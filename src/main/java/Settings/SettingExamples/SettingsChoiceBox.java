package Settings.SettingExamples;

import Settings.ProgramSettings;
import Settings.SettingExamples.SettingBaseGUI;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

import java.util.List;

public class SettingsChoiceBox<T> extends SettingBaseGUI {
    private final Label name;
    private final ComboBox<T> choiceBox;
    public SettingsChoiceBox(ProgramSettings setting, String name, List<T> toSet) {
        super(setting);
        ObservableList<T> list = FXCollections.observableArrayList(toSet);
        choiceBox = new ComboBox<>();
        choiceBox.setItems(list);
        list.forEach(item -> {
            if (item.toString().equals(setting.get())) {
                choiceBox.setValue(item);
            }
        });
        choiceBox.getSelectionModel().selectedItemProperty().addListener(
                (event, oldItem, newItem) ->
                this.write(newItem.toString())
        );
        this.name = new Label(name);
        base.getChildren().addAll(this.name, choiceBox);
    }

    @Override
    public void init(double x, double y) {
        super.init(x, y);
        setSize(x ,y);
        setGeometry();
    }

    @Override
    public void setSize(double x, double y) {
        super.setSize(x, y);
        Text widthCalculate = new Text(name.getText());
        widthCalculate.setFont(name.getFont());
        name.setMinSize(offset, y);
        name.setMaxSize(offset, y);
        choiceBox.setMinSize(x-widthCalculate.getLayoutBounds().getWidth()-7.5 ,y);
        choiceBox.setMaxSize(x-widthCalculate.getLayoutBounds().getWidth()-7.5, y);
    }

    @Override
    public void setGeometry() {
        AnchorPane.setTopAnchor(name, 0.0);
        AnchorPane.setLeftAnchor(name, 0.0);
        Text widthCalculate = new Text(name.getText());
        widthCalculate.setFont(name.getFont());
        AnchorPane.setTopAnchor(choiceBox, 0.0);
        AnchorPane.setLeftAnchor(choiceBox, offset);
    }

}
