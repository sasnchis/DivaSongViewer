package LogicAndObjects.Interfaces;

import javafx.scene.layout.Pane;

public interface Selectable {
    void select();
    default void unselect() {
        if (this instanceof Pane) {
            ((Pane) this).getChildren().setAll();
            ((Pane) this).getChildren().clear();
        }
    };
}
