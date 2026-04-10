package Apps.CustomUINodes.CustomUI.ContextMenus;

import Utility.MyUtilities;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;

public class EasyContextMenu extends ContextMenu {
//    private final MenuItem item1 = new MenuItem("Open in Explorer");;

    public EasyContextMenu() {
    }


    public void add(MenuItem menu, EventHandler<ActionEvent> event) {
//        MenuItem item = new MenuItem(setName);
        menu.setOnAction(event);
        getItems().add(menu);
    }

    public <T> void  copyName(T t) {
        MyUtilities.setClipboard(t.toString());
    }



}
