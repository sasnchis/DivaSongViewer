package Graphics.CustomUI.TableViewUtils;

import Graphics.CustomUI.ModsShowing.ModsTableView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableCell;


public class TableCheckbox<T> extends TableCell<T, Boolean> {
    private final CheckBox checkBox = new CheckBox();

    public TableCheckbox() {
        action();
    }

    @Override
    protected void updateItem(Boolean isSelected, boolean empty) {
        if (empty || isSelected == null) {
            setGraphic(null);
        } else {
            checkBox.setSelected(isSelected);
            setGraphic(checkBox);
            setAlignment(Pos.CENTER);
        }
    }

    public void action() {
    }

    public T getBean() {
        return super.getTableView().getItems().get(getIndex());
    }
    public CheckBox getCheckBox() {
        return checkBox;
    }

    public void setDisableBox(boolean b) {
        checkBox.setDisable(b);
    }

    public void addListenerBox(EventHandler<ActionEvent> event) {
        checkBox.setOnAction(event);
    }
}
