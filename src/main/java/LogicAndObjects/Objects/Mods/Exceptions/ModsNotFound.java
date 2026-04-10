package LogicAndObjects.Objects.Mods.Exceptions;

public class ModsNotFound extends ModsException {
    public ModsNotFound() {
    }

    public ModsNotFound(String message) {
        super(message);
    }

    public ModsNotFound(String message, Throwable cause) {
        super(message, cause);
    }

    public ModsNotFound(Throwable cause) {
        super(cause);
    }

    public ModsNotFound(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
