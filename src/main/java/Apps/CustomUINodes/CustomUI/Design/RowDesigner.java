package Apps.CustomUINodes.CustomUI.Design;

import Apps.CustomUINodes.Patterns.Styles;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import javafx.geometry.Insets;
import javafx.scene.control.TableRow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class RowDesigner<T> {

    public void setRowStyle(Styles style, TableRow<T> row) {
        Paint backColor;
        Paint borderPaint;
        switch (style) {
            case Light:
                backColor = Color.WHITESMOKE;
                borderPaint = Color.BLACK;
                break;
            case Dark:
                backColor = Color.GRAY;
                borderPaint = Color.GHOSTWHITE;
                break;
            default:
                LogWorker.out(LogLevel.CRASH, LogType.GENERAL, this.getClass(), "Theme not found.");
                throw new RuntimeException();
        }
        row.setBackground(new Background(new BackgroundFill(backColor, CornerRadii.EMPTY, Insets.EMPTY)));
        BorderStroke borderStroke = new BorderStroke(borderPaint, backColor, borderPaint, backColor,
                BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID,
                CornerRadii.EMPTY, new BorderWidths(1.5), Insets.EMPTY);
        row.setBorder(new Border(borderStroke));
    }
}
