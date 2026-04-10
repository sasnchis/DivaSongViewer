package Apps.AppPVScriptViewer;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVScript.Targets.TargetType;
import javafx.scene.image.Image;

import java.net.URL;

/**
 * Enum has same names with assets/Icons/Notes
 */
public enum TargetImages {
    // Triangle
    Triangle,
    Triangle_sync,
    N_Triangle,
    N_Triangle_sync,
    SuccessEffectTriangle,

    // Square
    Square,
    Square_sync,
    N_Square,
    N_Square_sync,
    SuccessEffectSquare,

    // Cross
    Cross,
    Cross_sync,
    N_Cross,
    N_Cross_sync,
    SuccessEffectCross,

    // Circle
    Circle,
    Circle_sync,
    N_Circle,
    N_Circle_sync,
    SuccessEffectCircle,

    // SlideL
    SlideL,
    SlideL_sync,
    N_SlideL,
    N_SlideL_sync,
    SuccessEffectSlideL,

    // SlideR
    SlideR,
    SlideR_sync,
    N_SlideR,
    N_SlideR_sync,
    SuccessEffectSlideR,

    // Slide Chain
    SlideChainL,
    SlideChainL_sync,
    SlideChainR,
    SlideChainR_sync,

    Hold,
    Hold_sync,
    ;
    private final Image image;
    private final ClassLoader classLoader = getClass().getClassLoader();

    TargetImages() {
        try {
            URL imageUrl = classLoader.getResource("assets/Icons/Notes/" + this + ".png");
            image = new Image(imageUrl.toExternalForm());
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRASH, LogType.GENERAL, getClass(), "Can't find image for " + this, e);
            throw new RuntimeException();
        }
    }

    public static Image getAppearByType(TargetType type, boolean sync, boolean success) {
        if (type == null) return null;
        if (sync) {
            switch (type) {
                case Triangle:
                    return Triangle_sync.image;
                case Square:
                    return Square_sync.image;
                case Cross:
                    return Cross_sync.image;
                case Circle:
                    return Circle_sync.image;
                case SlideL:
                    return SlideL_sync.image;
                case SlideR:
                    return SlideR_sync.image;
                case SlideChainL:
                    return SlideChainL_sync.image;
                case SlideChainR:
                    return SlideChainR_sync.image;
            }
        } else if (success) {
            switch (type) {
                case Triangle:
                    return SuccessEffectTriangle.image;
                case Square:
                    return SuccessEffectSquare.image;
                case Cross:
                    return SuccessEffectCross.image;
                case Circle:
                    return SuccessEffectCircle.image;
                case SlideL:
                    return SuccessEffectSlideL.image;
                case SlideR:
                    return SuccessEffectSlideR.image;
            }
        } else {
            switch (type) {
                case Triangle:
                    return Triangle.image;
                case Square:
                    return Square.image;
                case Cross:
                    return Cross.image;
                case Circle:
                    return Circle.image;
                case SlideL:
                    return SlideL.image;
                case SlideR:
                    return SlideR.image;
                case SlideChainL:
                    return SlideChainL.image;
                case SlideChainR:
                    return SlideChainR.image;
            }
        }
        LogWorker.out(LogLevel.CRASH, LogType.GENERAL, TargetImages.class, "Can't find image for " + type);
        return null;
    }

    public static Image getTargetByType(TargetType type, boolean sync) {
        if (type == null) return null;
        if (sync) {
            switch (type) {
                case Triangle:
                    return N_Triangle_sync.image;
                case Square:
                    return N_Square_sync.image;
                case Cross:
                    return N_Cross_sync.image;
                case Circle:
                    return N_Circle_sync.image;
                case SlideL:
                    return N_SlideL_sync.image;
                case SlideR:
                    return N_SlideR_sync.image;
                case SlideChainL:
                    return SlideChainL_sync.image;
                case SlideChainR:
                    return SlideChainR_sync.image;
            }
        } else {
            switch (type) {
                case Triangle:
                    return N_Triangle.image;
                case Square:
                    return N_Square.image;
                case Cross:
                    return N_Cross.image;
                case Circle:
                    return N_Circle.image;
                case SlideL:
                    return N_SlideL.image;
                case SlideR:
                    return N_SlideR.image;
                case SlideChainL:
                    return SlideChainL.image;
                case SlideChainR:
                    return SlideChainR.image;
            }
        }
        LogWorker.out(LogLevel.CRASH, LogType.GENERAL, TargetImages.class, "Can't find image for " + type);
        return null;
    }

    public static Image getHold(boolean sync) {
        if (sync) return Hold.image;
        else return Hold_sync.image;
    }
}
