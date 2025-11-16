package Objects.Songs;

import Excel.CustomCellStyles;
import Excel.ExcelHelper;
import Excel.ExcelType;
import CustomExceptions.LogsTypes;
import CustomExceptions.NoDifficulties;
import Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo_Types;
import Objects.PVDB.PvDbTypes.PvDb_2_Type;
import Utility.Logs;

import static Excel.CustomCellStyles.*;

public enum SongExcel implements ExcelType<Songs> {
    SONG_ID(NUMERIC, "Id"),
    FROM_MOD(STRING, "From mod"),
    SONG_NAME_JP(STRING, "NameJPN"),
    SONG_NAME_EN(STRING, "Name EN"),
    SONG_NAME_READING(STRING, "Name JPN Reading"),
    SONG_STATUS(STRING, "Status"),
    BPM(NUMERIC, "BPM"),
    DATE(CustomCellStyles.DATE, "Date"),
    MOVIE_FILE(FOLDERLINK, "Movie Target File"),
    SONG_FILE(FOLDERLINK, "Song Target File"),
    SABI_PLAY_TIME(NUMERIC, "Sabi Play Time"),
    SABI_START(NUMERIC, "Sabi Start"),
    STANDARD_SE(STRING, "SE sound"),
    STANDARD_SE_SLIDE(STRING, "SE slide sound"),
    STANDARD_SE_TOUCH(STRING, "SE slide touch sound"),
    ARRANGER(STRING, "Arranger"), // + EN
    LYRICS(STRING, "Lyrics"), // + EN
    MUSIC(STRING, "Music"), // + EN
    PV_EDITOR(STRING, "PvEditor"), // + EN
    ILLUSTRATOR(STRING, "Illustrator"), // + EN
    EASY(NUMERIC_DOT_1, "Diff Easy"),
    NORMAL(NUMERIC_DOT_1, "Diff Normal"),
    HARD(NUMERIC_DOT_1, "Diff Hard"),
    EXTREME(NUMERIC_DOT_1, "Diff Extreme"),
    EXTRA_EXTREME(NUMERIC_DOT_1, "Diff ExtraExtreme")
    ;
    private final CustomCellStyles type;
    private final String name;

    SongExcel(CustomCellStyles type, String name) {
        this.type = type;
        this.name = name;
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
        try {
            switch (this) {
                // ID
                case SONG_ID:
                    return new ExcelHelper(song.getId() + "", this.type);
                case FROM_MOD:
                    return new ExcelHelper(song.getMod().toString(), this.type);
                // Names
                case SONG_NAME_JP:
                    return new ExcelHelper(song.getName(PvDb_2_Type.song_name), this.type);
                case SONG_NAME_EN:
                    return new ExcelHelper(song.getName(PvDb_2_Type.song_name_en), this.type);
                case SONG_NAME_READING:
                    return new ExcelHelper(song.getName(PvDb_2_Type.song_name_reading), this.type);
                // Status
                case SONG_STATUS:
                    return new ExcelHelper(song.getStatus().toString(), this.type);
                // Level 2
                case BPM:
                    return new ExcelHelper(song.getPvDb().getPvDb(PvDb_2_Type.bpm).getText(), this.type);
                case DATE:
                    return new ExcelHelper(song.getPvDb().getPvDb(PvDb_2_Type.date).getText(), this.type);
                case MOVIE_FILE:
                    return new ExcelHelper(song.getPvDb().getPvDb(PvDb_2_Type.movie_file_name).getText(), this.type);
                case SONG_FILE:
                    return new ExcelHelper(song.getPvDb().getPvDb(PvDb_2_Type.song_file_name).getText(), this.type);
                case STANDARD_SE:
                    return new ExcelHelper(song.getPvDb().getPvDb(PvDb_2_Type.se_name).getText(), this.type);
                case STANDARD_SE_SLIDE:
                    return new ExcelHelper(song.getPvDb().getPvDb(PvDb_2_Type.slide_name).getText(), this.type);
                case STANDARD_SE_TOUCH:
                    return new ExcelHelper(song.getPvDb().getPvDb(PvDb_2_Type.slidertouch_name).getText(), this.type);
                // Getting SONGINFO
                case ARRANGER:
                    return new ExcelHelper(song.getSongInfo().getByTypeAsString(SongInfo_Types.ARRANGER), this.type);
                case LYRICS:
                    return new ExcelHelper(song.getSongInfo().getByTypeAsString(SongInfo_Types.LYRICS), this.type);
                case MUSIC:
                    return new ExcelHelper(song.getSongInfo().getByTypeAsString(SongInfo_Types.MUSIC), this.type);
                case PV_EDITOR:
                    return new ExcelHelper(song.getSongInfo().getByTypeAsString(SongInfo_Types.PV_EDITOR), this.type);
                case ILLUSTRATOR:
                    return new ExcelHelper(song.getSongInfo().getByTypeAsString(SongInfo_Types.ILLUSTRATOR), this.type);
            }

            try {
                double diff;
                String out = "";
                switch (this) {
                    // Getting Diff
                    case EASY:
                        diff = song.getDiffLevel(Difficulty_3_Level.EASY);
                        out = diff == -1 ? "" : String.valueOf(diff);
                        return new ExcelHelper(out, this.type);
                    case NORMAL:
                        diff = song.getDiffLevel(Difficulty_3_Level.NORMAL);
                        out = diff == -1 ? "" : String.valueOf(diff);
                        return new ExcelHelper(out, this.type);
                    case HARD:
                        diff = song.getDiffLevel(Difficulty_3_Level.HARD);
                        out = diff == -1 ? "" : String.valueOf(diff);
                        return new ExcelHelper(out, this.type);
                    case EXTREME:
                        diff = song.getDiffLevel(Difficulty_3_Level.EXTREME);
                        out = diff == -1 ? "" : String.valueOf(diff);
                        return new ExcelHelper(out, this.type);
                    case EXTRA_EXTREME:
                        diff = song.getDiffLevel(Difficulty_3_Level.EXTRA_EXTREME);
                        out = diff == -1 ? "" : String.valueOf(diff);
                        return new ExcelHelper(out, this.type);
                }
            } catch (NoDifficulties e) {
                Logs.out(LogsTypes.INFO, "For " + song + " diff " + this + " not found.");
            }
        } catch (NullPointerException e) {
            return new ExcelHelper("", STRING);
        }

        return new ExcelHelper("", STRING);
    }

    public String getName() {
        return name;
    }
}
