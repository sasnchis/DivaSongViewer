package Apps.CustomUINodes.CustomUI.TableViewUtils;

import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.TableCell;

public class TableCanvas<T> extends TableCell<T, Canvas> {
    @Override
    protected void updateItem(Canvas canvas, boolean empty) {
        if (empty || canvas == null) {
            setGraphic(null);
        } else {
            setGraphic(canvas);
            setAlignment(Pos.CENTER);
        }
    }
}
