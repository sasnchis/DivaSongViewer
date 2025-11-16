package Objects.Mods;

import Excel.CustomCellStyles;
import Excel.ExcelHelper;
import Excel.ExcelType;
import Resourses.App.Globals;

import static Excel.CustomCellStyles.*;

public enum ModsExcel implements ExcelType<Mods> {
    NAME(STRING, "Name"),
    STATUS(STRING, "Status"),
    DESCRIPTION(STRING, "Description"),
    AUTHOR(STRING, "Author(s)"),
    VERSION(STRING, "Version"),
    PATH(STRING, "Path"),
    GAMEBANANALINK(HYPERLINK, "Link"),
    NUMSONGS(NUMERIC, "SongsNum"),


    ;

    private final CustomCellStyles type;
    private final String name;

    ModsExcel(CustomCellStyles type, String name) {
        this.type = type;
        this.name = name;
    }

    public static ModsExcel getByName(String text) {
        for (ModsExcel excel : ModsExcel.values()) {
            if (excel.name.equals(text)) {
                return excel;
            }
        }
        throw new RuntimeException("Can't find SongExcel");
    }

    @Override
    public ExcelHelper get(Mods mod) {
        try {
            String output;
            switch (this) {
                case NAME:
                    return new ExcelHelper(mod.toString(), this.type);
                case STATUS:
                    return new ExcelHelper(mod.getConfig().getStatus().toString(), this.type);
                case DESCRIPTION:
                    output = mod.getConfig().getDescription();
                    if (output == null || output.equals("UNKNOWN")) output = mod.getJson().getDescription();
                    return new ExcelHelper(output, this.type);
                case AUTHOR:
                    output = mod.getConfig().getAuthor();
                    if (output == null || output.equals("UNKNOWN")) output = mod.getJson().getSubmitter();
                    return new ExcelHelper(output, this.type);
                case VERSION:
                    output = mod.getConfig().getVersion();
                    return new ExcelHelper(output, this.type);
                case PATH:
                    return new ExcelHelper(mod.getTargetDir(), this.type);
                case GAMEBANANALINK:
                    output = mod.getJson().getHomepage();
                    return new ExcelHelper(output, this.type);
                case NUMSONGS:
                    return new ExcelHelper(Globals.SONG_LIST.parallelStream().filter(song -> song.getMod() == mod).count(), this.type);
            }
        } catch (Exception e) {
            return new ExcelHelper("UNKNOWN", this.type);
        }
        return new ExcelHelper("UNKNOWN", this.type);
    }

    public String getName() {
        return name;
    }
}
