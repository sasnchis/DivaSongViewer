package LogicAndObjects.Objects.PVDB;

import GlobalResourses.App.Globals;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.CustomExceptions.PvDbLineNotFound;
import LogicAndObjects.Objects.Mods.ModHelper;
import LogicAndObjects.Objects.Mods.Mods;

import java.io.File;
import java.util.ArrayList;

import static LogicAndObjects.Objects.PVDB.PvDbFile.checkPvDbFile;

public abstract class MainPvDb {
    protected ArrayList<PvDbUnit> pvdb;
    private final PvDbFile targetFile;

    public MainPvDb(File targetFile) throws IncorrectFile {
        if (targetFile == null) throw new IncorrectFile("Null file found.");
        if (!PvDbFile.isPvDb(targetFile))
            this.targetFile = new PvDbFile(checkPvDbFile(targetFile));
        else
            this.targetFile = new PvDbFile(targetFile);
        init();
    }

    public MainPvDb(File targetFile, ArrayList<PvDbUnit> pvdb) throws IncorrectFile {
        if (targetFile == null) throw new IncorrectFile("Null file found.");
        this.pvdb = pvdb;
        if (!PvDbFile.isPvDb(targetFile))
            this.targetFile = new PvDbFile(checkPvDbFile(targetFile));
        else
            this.targetFile = new PvDbFile(targetFile);
        init();
    }

    public MainPvDb(Mods mod) throws IncorrectFile {
        this(new File(mod.getTargetDir()));
        init();
    }

    public ArrayList<PvDbUnit> getUnits() {
        return pvdb;
    }

    public Mods getMod() {
        return ModHelper.getByFilePath(Globals.MOD_LIST, targetFile.file.getParentFile().getParent());
    }

    public PvDbFile getPvDbFile() {
        return targetFile;
    }

    public File getFile() {
        return targetFile.file;
    }

    public File getPath() {
        return targetFile.file.getParentFile();
    }

    public void setPvdb(ArrayList<PvDbUnit> pvdb) {
        this.pvdb = pvdb;
    }

    public abstract void init();

    public static PvDbUnit get(String str) {
        try {
            return new PvDbUnit(str);
        } catch (PvDbLineNotFound e) {
            return new PvDbUnit(str, true);
        }
    }

    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("TargetFile " + targetFile + ", pvdb:\n");
        pvdb.forEach(unit -> out.append("\t").append(unit).append("\n"));
        return out.toString();
    }
}
