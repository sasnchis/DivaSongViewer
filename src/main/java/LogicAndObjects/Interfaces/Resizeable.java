package LogicAndObjects.Interfaces;

import javafx.scene.Node;
import javafx.scene.layout.Pane;

public interface Resizeable {

    void setSize(double width, double height);

    default void setSizeBranch(double width, double height) {
        setSize(width, height);
        if (this instanceof Pane) {
            for (Node node : ((Pane) this).getChildren())
                if (node instanceof Resizeable)
                    ((Resizeable) node).setSizeBranch(width, height);
        }
    }
}
