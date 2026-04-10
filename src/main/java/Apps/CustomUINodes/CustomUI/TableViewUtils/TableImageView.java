package Apps.CustomUINodes.CustomUI.TableViewUtils;

import javafx.geometry.Pos;
import javafx.scene.control.TableCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class TableImageView<T> extends TableCell<T, String> {

    @Override
    protected void updateItem(String path, boolean empty) {
        if (empty || path == null || path.isEmpty()) {
            setGraphic(null);
        } else {
            Image image = new Image(path);
            setGraphic(new ImageView(image));
            setAlignment(Pos.CENTER);
        }

    }
}
