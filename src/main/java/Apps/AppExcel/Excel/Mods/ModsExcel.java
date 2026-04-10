package Apps.AppExcel.Excel.Mods;

import Apps.AppExcel.Excel.CustomCellStyles;
import Apps.AppExcel.Excel.ExcelHelper;
import Apps.AppExcel.Excel.ExcelType;
import GlobalResourses.App.Globals;
import LogicAndObjects.Objects.Mods.Mods;

import java.util.function.Function;

import static Apps.AppExcel.Excel.CustomCellStyles.*;

public enum ModsExcel implements ExcelType<Mods> {
    NAME(STRING, "Name", Mods::toString),
    STATUS(STRING, "Status", mod -> {try { return Boolean.toString(mod.getModConfig().getStatus()); } catch (Exception e) {return "ERROR";}}),
    DESCRIPTION(STRING, "Description", mod -> {try { return mod.getModConfig().getDescription(); } catch (Exception e) {return "ERROR";}}),
    AUTHOR(STRING, "Author(s)", mod -> {try { return mod.getModConfig().getAuthor(); } catch (Exception e) {return "ERROR";}}),
    VERSION(STRING, "Version", mod -> {try { return mod.getModConfig().getVersion(); } catch (Exception e) {return "ERROR";}}),
    PATH(STRING, "Path", Mods::getTargetDir),
    GAMEBANANA_LINK(HYPERLINK, "Link", mod -> mod.getJson().getHomepage()),
    NUM_SONGS(NUMERIC, "SongsNum", mod -> Long.toString(Globals.SONG_LIST.parallelStream().filter(song -> song.getMod() == mod).count())),


    ;

    private final CustomCellStyles type;
    private final String name;
    private final Function<Mods, String> func;

    ModsExcel(CustomCellStyles type, String name, Function<Mods, String> func) {
        this.type = type;
        this.name = name;
        this.func = func;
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
        if (mod == null) return null;
        return new ExcelHelper(func.apply(mod), this.type);
    }

    public String getName() {
        return name;
    }
}
