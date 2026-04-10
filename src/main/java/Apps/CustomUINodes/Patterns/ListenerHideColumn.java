package Apps.CustomUINodes.Patterns;

import Apps.CustomUINodes.CustomUI.TableViewUtils.StylizedTableView;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ListenerHideColumn<T> implements ChangeListener<Boolean> {
    private final TableColumn<T, ?> anyCol;
    private final TableView<T> tableView;

    public ListenerHideColumn(TableColumn<T, ?> anyCol, TableView<T> tableView) {
        this.anyCol = anyCol;
        this.tableView = tableView;
    }
    public ListenerHideColumn(TableColumn<T, ?> anyCol) {
        this.anyCol = anyCol;
        this.tableView = anyCol.getTableView();
    }

    @Override
    public void changed(ObservableValue obs, Boolean oldValue, Boolean newValue) {
        if (newValue) {
            tableView.getColumns().add(anyCol);
        } else {
            tableView.getColumns().remove(anyCol);
        }

        if (tableView instanceof StylizedTableView) {
            ((StylizedTableView<?>) tableView).resizeColumns();
        }
    }
}
