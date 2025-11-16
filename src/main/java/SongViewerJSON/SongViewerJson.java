package SongViewerJSON;

import CustomExceptions.LogsTypes;
import Objects.Mods.Mods;
import Utility.Logs;
import Utility.MyUtilities;

import java.io.File;
import java.util.ArrayList;

public class SongViewerJson {

    private final File file = new File(MyUtilities.getRuntimePath()+"configSV.json");
    private SVBase songViewerConfig = new SVBase();

    public SongViewerJson() {
        if (!file.exists()) createFile();
    }

    private void createFile() {
        try {
            file.createNewFile();
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Can't create configSV.json. " + e.getMessage());
            e.printStackTrace();
            System.exit(101);
        }
    }

    /**
     *  SV  (configSV.json) - mods object array (name, version, enabled)
     *  DMM (config.json)   - mods object array (name, enabled, selected) - (SELECTED FOR WHAT??? i think its useless)
     *  DML (config.toml)   - mods NAMES array (in 1 line with [] and ", " as delimiter)
     *
     *  DML - порядок запуска только с включёнными модами
     *
     *  DMM - SV синхронизация
     *  1. При запуске SV должен автоматически считываться файл DMM и записываться свой файл SV
     *  2. SV должен автоматически записывать свои изменения в файл DMM и свой файл
     *  3. SV должен автоматически подтягивать изменения файла DMM и вносить в свой файл
     */

    /** TODO LIST
     *  Нужно сделать
     *  1. Парсер из DMM в SV и наоборот
     *  2. Сделать обсервер изменений файла DMM
     *  3. Сделать обсервер на добавление папки MODS
     */

    public void update(ArrayList<Mods> mods) { // MUST BE SORTED WITH PRIORITY

    }

}
