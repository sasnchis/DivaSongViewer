package Apps.CustomUINodes.CustomUI.TableViewUtils;

import Apps.CustomUINodes.Patterns.*;
import LogicAndObjects.Interfaces.Loading;
import LogicAndObjects.Interfaces.Resizeable;
import LogicAndObjects.Interfaces.Stylized;
import Utility.MyUtilities;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.Collection;

public abstract class StylizedTableView<T> extends TableView<T> implements Stylized, Resizeable, Loading<T> {
    private final ContextMenu headerMenu = new ContextMenu();

    @Override
    public void setSize(double width, double height) {
        this.setMaxSize(width * 2 / 3, height - 87.5);
        this.setMinSize(width * 2 / 3, height - 87.5);
    }

    protected void initContextMenu(TableColumn<T, ?> anyCol) {
        CheckMenuItem menuItem = new CheckMenuItem(anyCol.getText());
        menuItem.setSelected(true);
        menuItem.selectedProperty().addListener(new ListenerHideColumn<>(anyCol, this));
        headerMenu.getItems().add(menuItem);
        this.setContextMenu(headerMenu);
    }

    @Override
    public void load(Collection<T> toLoad) {
        ObservableList<T> toSet = FXCollections.observableArrayList(toLoad);
        this.getItems().setAll(toSet);
    }

    public void addClipboard() {
        this.addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
            if ((keyEvent.getCode() == KeyCode.COPY) || (keyEvent.isControlDown() & keyEvent.getCode() == KeyCode.C)) {
                if (super.getSelectionModel().getSelectedItem() != null)
                    MyUtilities.setClipboard(super.getSelectionModel().getSelectedItem().toString());
            }
        });
    }

    public abstract void resizeColumns();
}
