package Apps.CustomUINodes.CustomUI.TableViewUtils;

import javafx.scene.control.TableCell;

public class TableString<T> extends TableCell<T, String> {
    @Override
    protected void updateItem(String s, boolean empty) {
        if (empty || s == null) {
            setText("");
        } else {
            setText(s);
        }
    }
}
