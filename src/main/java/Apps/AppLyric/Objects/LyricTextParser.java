package Apps.AppLyric.Objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LyricTextParser {
    public static List<String> parseTextToList(String str) {
        if (str.contains("\n"))
            return new ArrayList<>(List.of(str.split("\n")));
        else
            return Collections.singletonList(str);
    }
}
