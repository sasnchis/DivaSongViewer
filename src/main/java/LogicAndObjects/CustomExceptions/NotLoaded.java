package LogicAndObjects.CustomExceptions;

public class NotLoaded extends Exception {
    public NotLoaded() {
    }

    public NotLoaded(String message) {
        super(message);
    }

    public NotLoaded(String message, Throwable cause) {
        super(message, cause);
    }

    public NotLoaded(Throwable cause) {
        super(cause);
    }

    public NotLoaded(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
