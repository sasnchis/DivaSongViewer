package LogicAndObjects.Objects.Mods.Exceptions;

public class ModsException extends Exception {
    public ModsException() {
    }

    public ModsException(String message) {
        super(message);
    }

    public ModsException(String message, Throwable cause) {
        super(message, cause);
    }

    public ModsException(Throwable cause) {
        super(cause);
    }

    public ModsException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
