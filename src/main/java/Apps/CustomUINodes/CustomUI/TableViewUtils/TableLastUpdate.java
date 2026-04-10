package Apps.CustomUINodes.CustomUI.TableViewUtils;


import LogicAndObjects.Objects.Mods.Mods;
import javafx.scene.control.TableCell;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TableLastUpdate extends TableCell<Mods, Long> {
    private static SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy");
    @Override
    protected void updateItem(Long lastUpdate, boolean empty) {
        if (empty) {
            setText("");
        } else {
            setText(formatter.format(new Date(lastUpdate)));
        }
    }

    public static boolean setFormatter(String dateFormat) {
        try {
            SimpleDateFormat newFormat = new SimpleDateFormat(dateFormat);
            formatter = newFormat;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static SimpleDateFormat getFormatter() {
        return formatter;
    }
}
