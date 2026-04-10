package Apps.AppLyric.Objects;


import Apps.AppLyric.Exceptions.LyricFileNotFound;
import LogicAndObjects.Objects.Songs.Songs;
import Apps.AppLyric.Exceptions.TomlParserException;
import org.tomlj.TomlArray;
import org.tomlj.TomlParseResult;
import org.tomlj.TomlTable;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LyricFile {
    private LocalTime timeOffset;
    private ArrayList<CustomLyric> lyrics;

    public LyricFile(LocalTime timeOffset, ArrayList<CustomLyric> lyrics) {
        this.timeOffset = timeOffset;
        this.lyrics = lyrics;
    }

    /**
     * @param file - lyric toml file (see LyricsPatch (<a href="https://gamebanana.com/mods/414986">...</a>) for naming.
     * @throws TomlParserException when can't get lyrics by key - can't create any object
     * @throws IOException when can't read the file
     */
    public LyricFile(String file) throws TomlParserException, IOException {
        TomlParseResult tomlParseResult = org.tomlj.Toml.parse(Paths.get(file));
        timeOffset = tomlParseResult.getLocalTime("offset");
        TomlArray getLyrics = tomlParseResult.getArrayOrEmpty("lyrics");
        if (getLyrics == null) throw new TomlParserException();
        lyrics = new ArrayList<>();
        for (int i = 0; i < getLyrics.size(); i++) {
            TomlTable tt = getLyrics.getTable(i);
            lyrics.add(new CustomLyric(tt));
        }
    }

    public LyricFile(File file) throws TomlParserException, IOException {
        this(file.getAbsolutePath());
    }

    public LocalTime getTimeOffset() {
        return timeOffset;
    }

    public ArrayList<CustomLyric> getLyrics() {
        return lyrics;
    }

    public void setTimeOffset(LocalTime timeOffset) {
        this.timeOffset = timeOffset;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        if (timeOffset != null)
            builder.append("offset").append(" = ").append(timeOffset.toString()).append("\n");
        builder.append("lyrics").append(" = ").append("[").append("\n");
        lyrics.forEach(lyric -> builder.append("\t{").append(lyric.toString()).append("}").append("\n"));
        builder.append("]");
        return builder.toString();
    }
}

