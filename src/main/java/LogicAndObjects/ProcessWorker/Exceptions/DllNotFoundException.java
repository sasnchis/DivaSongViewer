package LogicAndObjects.ProcessWorker.Exceptions;

public class DllNotFoundException extends Exception{
    public DllNotFoundException() {
    }

    public DllNotFoundException(String message) {
        super(message);
    }

    public DllNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public DllNotFoundException(Throwable cause) {
        super(cause);
    }

    public DllNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
