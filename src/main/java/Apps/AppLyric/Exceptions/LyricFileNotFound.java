package Apps.AppLyric.Exceptions;

import java.io.FileNotFoundException;

public class LyricFileNotFound extends FileNotFoundException {
    public LyricFileNotFound() {
    }

    public LyricFileNotFound(String message) {
        super(message);
    }
}
