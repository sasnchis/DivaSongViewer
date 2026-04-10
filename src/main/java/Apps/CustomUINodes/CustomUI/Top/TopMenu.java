package Apps.CustomUINodes.CustomUI.Top;

import LogicAndObjects.Interfaces.MyAction;
import LogicAndObjects.Interfaces.Stylized;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

public class TopMenu extends AnchorPane implements Stylized, MyAction {
    private MyAction action;
    private boolean before = false;
    private final Label label;
    public TopMenu(String text) {
        this.setId("top_menu");
        this.setMinHeight(20.0);
        this.setMaxHeight(20.0);
        Text textForBounds = new Text(text);
        this.setMinWidth(textForBounds.getBoundsInLocal().getWidth()+5);
        this.setMaxWidth(textForBounds.getBoundsInLocal().getWidth()+5);

        label = new Label(text);

        setStyle();
        addEventHandler(MouseEvent.MOUSE_EXITED, mouseEvent -> {
            before = false;
        });
        addEventHandler(MouseEvent.MOUSE_PRESSED, mouseEvent -> {
            if (mouseEvent.isPrimaryButtonDown()) {
                before = true;
            }
        });
        addEventHandler(MouseEvent.MOUSE_RELEASED, mouseEvent -> {
            if (before)
                action();
        });
        AnchorPane.setLeftAnchor(label, 2.5);
        this.getChildren().setAll(label);
    }

    @Override
    public void action() {
        if (action != null)
            action.action();
    }

    public void setAction(MyAction action) {
        this.action = action;
    }
}
