package Interfaces;

import CustomExceptions.LogsTypes;
import Graphics.Patterns.Styles;
import Resourses.App.Globals;
import Utility.Logs;
import javafx.scene.Parent;

public interface Stylized {
    default void setStyle(Styles style) {
        String className = this.getClass().getSimpleName().toLowerCase();
        try {
            String css = this.getClass().getResource("/assets/css/" + className + "_" + style.getName() + ".css").toExternalForm();
            set(css);
        } catch (Exception e) {
            System.out.println(className);
            Logs.out(LogsTypes.CRITICAL, "Can't find theme: " + "/assets/css/" + className + "_" + style.getName() + ".css");
        }
    }

    default void set(String pathToCss) {
        if (this instanceof Parent) {
            ((Parent) this).getStylesheets().clear();
            ((Parent) this).getStylesheets().setAll(pathToCss);
        }
    }

    default void setStyle() {
        Globals.STYLE.addListener((obs, old, newValue) -> setStyle(newValue));
        setStyle(Globals.STYLE.getValue());
    }

    default String getStyle(Styles style) {
        String className = this.getClass().getSimpleName().toLowerCase();
        try {
            return this.getClass().getResource("/assets/css/" + className + "_" + style.getName() + ".css").toExternalForm();
        } catch (Exception e) {
            System.out.println(className);
            Logs.out(LogsTypes.CRITICAL, "Can't find theme: " + "/assets/css/" + className + "_" + style.getName() + ".css");
            return "";
        }
    }
}
