package Apps.AppLyric.Exceptions;

public class TomlException extends Exception{
    public TomlException() {
    }

    public TomlException(String message) {
        super(message);
    }

    public TomlException(String message, Throwable cause) {
        super(message, cause);
    }

    public TomlException(Throwable cause) {
        super(cause);
    }

    public TomlException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
