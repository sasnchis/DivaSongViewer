package Apps.HotkeysForApps;

import LogicAndObjects.Interfaces.MyAction;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;

public class HotKeyEventHelper {
    public static EventHandler<KeyEvent> getEvent(HotKeyListUIBase hotKeyType, MyAction action) {
        return keyEvent -> {
            HotKey hotKey = hotKeyType.getHotKey();
            if (hotKey == null) return;
            if (
                    (hotKey.CTRL == keyEvent.isControlDown()) &&
                    (hotKey.SHIFT == keyEvent.isShiftDown()) &&
                    (hotKey.ALT == keyEvent.isAltDown()) &&
                    (hotKey.key == keyEvent.getCode())
            ) {
                action.action();
            }
        };
    }
}
