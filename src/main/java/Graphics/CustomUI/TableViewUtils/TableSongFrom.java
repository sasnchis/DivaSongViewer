package Graphics.CustomUI.TableViewUtils;

import Mods.Mods;
import Songs.Songs;
import javafx.scene.control.TableCell;

public class TableSongFrom extends TableCell<Songs, Mods> {

    public TableSongFrom() {
    }

    @Override
    protected void updateItem(Mods mods, boolean empty) {
        if (empty || mods == null) {
            setText("");
        } else {
            setText(mods.toString());
        }

    }
}
