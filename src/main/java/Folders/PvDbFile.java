package Folders;

import CustomExceptions.IncorrectFile;
import Utility.ReadersAndWriters.PvDbReader;

import java.util.ArrayList;

public class PvDbFile extends BaseFile {
    private final PvDbReader reader;
    public PvDbFile(String fullPath) throws IncorrectFile {
        super(fullPath);
        reader = new PvDbReader(getPath(), getFileName());
        if (!reader.isPvDb()) throw new IncorrectFile(fullPath + " isn't pvdb");
    }

    public PvDbFile(BaseFile file) throws IncorrectFile {
        super(file.getFullPath());
        reader = new PvDbReader(getPath(), getFileName());
        if (!reader.isPvDb()) throw new IncorrectFile(file.getPath() + " isn't pvdb");
    }

    public static boolean isPvDb(String fileName) {
        return fileName.toLowerCase().contains("pv_db.txt");
    }

    public ArrayList<String> readPvDb() {
        return reader.read();
    }

}
