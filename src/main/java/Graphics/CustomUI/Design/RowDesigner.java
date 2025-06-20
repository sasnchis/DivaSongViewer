package Graphics.CustomUI.Design;

import Graphics.Patterns.Styles;
import CustomExceptions.LogsTypes;
import Utility.Logs;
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
                Logs.out(LogsTypes.CRITICAL, "Theme not found for " + getClass());
                throw new RuntimeException();
        }
        row.setBackground(new Background(new BackgroundFill(backColor, CornerRadii.EMPTY, Insets.EMPTY)));
        BorderStroke borderStroke = new BorderStroke(borderPaint, backColor, borderPaint, backColor,
                BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID, BorderStrokeStyle.SOLID,
                CornerRadii.EMPTY, new BorderWidths(1.5), Insets.EMPTY);
        row.setBorder(new Border(borderStroke));
    }
}
