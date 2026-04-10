package Apps.AppAAMain.SongShowing;

import LogicAndObjects.Objects.Songs.Songs;
import javafx.geometry.Pos;
import javafx.scene.control.TableCell;

public class TableSongDiff extends TableCell<Songs, Double> {
    @Override
    protected void updateItem(Double aDouble, boolean empty) {
        if (empty || aDouble == null) {
            setText("");
        } else {
            setText(aDouble.toString());
            setAlignment(Pos.CENTER);
        }
    }
}
