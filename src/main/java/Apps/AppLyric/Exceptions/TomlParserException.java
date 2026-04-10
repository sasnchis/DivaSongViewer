package Apps.AppLyric.Exceptions;

public class TomlParserException extends TomlException {
    public TomlParserException() {
    }

    public TomlParserException(String message) {
        super(message);
    }

    public TomlParserException(String message, Throwable cause) {
        super(message, cause);
    }

    public TomlParserException(Throwable cause) {
        super(cause);
    }

    public TomlParserException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
