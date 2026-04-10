package Apps.AppAAMain.ModsShowing;

import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsType;
import javafx.scene.control.TableCell;

import java.util.Set;

public class TableModsType extends TableCell<Mods, Set<ModsType>> {
    @Override
    protected void updateItem(Set<ModsType> typesList, boolean empty) {
        if (empty || typesList == null) {
            setText("");
        } else {
            final StringBuilder build = new StringBuilder();
            typesList.forEach(type -> build.append(type).append(" | "));
            setText(build.toString());
        }
    }
}
