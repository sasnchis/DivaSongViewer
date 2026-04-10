package LogicAndObjects.Objects.Mods.Exceptions;

public class ModConfigException extends ModsException {
    public ModConfigException() {
    }

    public ModConfigException(String message) {
        super(message);
    }

    public ModConfigException(String message, Throwable cause) {
        super(message, cause);
    }

    public ModConfigException(Throwable cause) {
        super(cause);
    }

    public ModConfigException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
