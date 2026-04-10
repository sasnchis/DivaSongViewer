package Apps.AppExcel.Excel.Songs;

import Apps.AppExcel.Excel.CustomCellStyles;
import Apps.AppExcel.Excel.ExcelHelper;
import Apps.AppExcel.Excel.ExcelType;
import LogicAndObjects.CustomExceptions.NoDifficulties;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo_Types;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import LogicAndObjects.Objects.Songs.Songs;

import java.util.function.Function;

import static Apps.AppExcel.Excel.CustomCellStyles.*;

public enum SongExcel implements ExcelType<Songs> {
    SONG_ID(NUMERIC, "Id", (song -> Long.toString(song.getId()))),
    FROM_MOD(STRING, "From mod", (song -> song.getMod().toString())),
    SONG_NAME_JP(STRING, "NameJPN", (song -> song.getName(PvDb_2_Type.song_name))),
    SONG_NAME_EN(STRING, "Name EN", (song -> song.getName(PvDb_2_Type.song_name_en))),
    SONG_NAME_READING(STRING, "Name JPN Reading", (song -> song.getName(PvDb_2_Type.song_name_reading))),
    SONG_STATUS(STRING, "Status", (song -> song.getStatus().toString())),
    BPM(NUMERIC, "BPM", (song -> song.getPvDb().getPvDb(PvDb_2_Type.bpm).getText())),
    DATE(CustomCellStyles.DATE, "Date", (song -> song.getPvDb().getPvDb(PvDb_2_Type.date).getText())),
    MOVIE_FILE(FOLDERLINK, "Movie Target File", (song -> song.getPvDb().getPvDb(PvDb_2_Type.movie_file_name).getText())),
    SONG_FILE(FOLDERLINK, "Song Target File", (song -> song.getPvDb().getPvDb(PvDb_2_Type.song_file_name).getText())),
//    SABI_PLAY_TIME(NUMERIC, "Sabi Play Time", (song -> song.getPvDb().getPvDb(PvDb_2_Type.sabi).getText())),
//    SABI_START(NUMERIC, "Sabi Start", (song -> song.getPvDb().getPvDb(PvDb_2_Type.sabi))),
    STANDARD_SE(STRING, "SE sound", (song -> song.getPvDb().getPvDb(PvDb_2_Type.se_name).getText())),
    STANDARD_SE_SLIDE(STRING, "SE slide sound", (song -> song.getPvDb().getPvDb(PvDb_2_Type.slide_name).getText())),
    STANDARD_SE_TOUCH(STRING, "SE slide touch sound", (song -> song.getPvDb().getPvDb(PvDb_2_Type.slidertouch_name).getText())),
    ARRANGER(STRING, "Arranger", (song -> song.getSongInfo().getByTypeAsString(SongInfo_Types.ARRANGER))), // + EN
    LYRICS(STRING, "Lyrics", (song -> song.getSongInfo().getByTypeAsString(SongInfo_Types.LYRICS))), // + EN
    MUSIC(STRING, "Music", (song -> song.getSongInfo().getByTypeAsString(SongInfo_Types.MUSIC))), // + EN
    PV_EDITOR(STRING, "PvEditor", (song -> song.getSongInfo().getByTypeAsString(SongInfo_Types.PV_EDITOR))), // + EN
    ILLUSTRATOR(STRING, "Illustrator", (song -> song.getSongInfo().getByTypeAsString(SongInfo_Types.ILLUSTRATOR))), // + EN
    EASY(NUMERIC_DOT_1, "Diff Easy", (song -> getDiff(song, Difficulty_3_Level.EASY))),
    NORMAL(NUMERIC_DOT_1, "Diff Normal", (song -> getDiff(song, Difficulty_3_Level.NORMAL))),
    HARD(NUMERIC_DOT_1, "Diff Hard", (song -> getDiff(song, Difficulty_3_Level.HARD))),
    EXTREME(NUMERIC_DOT_1, "Diff Extreme", (song -> getDiff(song, Difficulty_3_Level.EXTREME))),
    EXTRA_EXTREME(NUMERIC_DOT_1, "Diff ExtraExtreme", (song -> getDiff(song, Difficulty_3_Level.EXTRA_EXTREME)));
    private final CustomCellStyles type;
    private final String name;
    private final Function<Songs, String> func;

    SongExcel(CustomCellStyles type, String name, Function<Songs, String> func) {
        this.type = type;
        this.name = name;
        this.func = func;
    }


    public static SongExcel getByName(String text) {
        for (SongExcel excel : SongExcel.values()) {
            if (excel.name.equals(text)) {
                return excel;
            }
        }
        throw new RuntimeException("Can't find SongExcel");
    }

    public CustomCellStyles getType() {
        return type;
    }

    public ExcelHelper get(Songs song) {
        if (song == null) return new ExcelHelper("", this.type);
        String getValue = func.apply(song);
        if (getValue == null || getValue.isEmpty())
            return new ExcelHelper("", STRING);
        else
            return new ExcelHelper(getValue, this.type);
    }

    private static String getDiff(Songs song, Difficulty_3_Level diffLevel) {
        try {
            double diff = song.getDiffLevel(diffLevel);
            return diff == -1 ? "" : String.valueOf(diff);
        } catch (Exception ignored) {
        }
        return "";
    }


    public String getName() {
        return name;
    }
}
