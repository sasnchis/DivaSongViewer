package Apps.CustomUINodes.CustomUI.TableViewUtils;

import javafx.geometry.Pos;
import javafx.scene.control.TableCell;

public class TableInteger<T> extends TableCell<T, Integer> {
    @Override
    protected void updateItem(Integer integer, boolean empty) {
        if (empty || integer == null) {
            setText("");
        } else {
            setText(integer.toString());
            setAlignment(Pos.CENTER);
        }
    }
}
