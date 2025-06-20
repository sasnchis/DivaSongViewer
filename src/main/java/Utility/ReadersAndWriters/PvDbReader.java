package Utility.ReadersAndWriters;

import CustomExceptions.LogsTypes;
import CustomExceptions.IncorrectFile;
import Utility.Logs;
import Utility.MyUtilities;

import java.io.File;
import java.util.ArrayList;

public class PvDbReader extends TxtReader {

    public PvDbReader(String pathToFile, String fileName) throws IncorrectFile {
        super(pathToFile, fileName);
        if (!isPvDb()) throw new IncorrectFile(pathToFile + fileName + " isn't pvdb");
    }

    public PvDbReader(File file) throws IncorrectFile {
        super(file);
        if (!isPvDb()) throw new IncorrectFile(file.getPath() + " isn't pvdb");
    }

    public boolean isPvDb() {
        return file.getName().toLowerCase().endsWith("pv_db.txt");
    }

    @Override
    public String notEmpty(String s) {
        if (s.startsWith("pv_") || s.startsWith("#hide#pv_")) {
            return s; // correct
        } else {
            return null;
        }
    }

    public boolean isSorted() {
        ArrayList<String> pvdb = super.read();
        int outputError = 1;
        try {
            for (int i = 1; i < pvdb.size(); i++) {
                int equals = MyUtilities.stringComparator().compare(pvdb.get(i), pvdb.get(i-1));
                if (equals <= -1) {
                    new Logs(LogsTypes.SORTING_WARNING).out("Sorting error, " + pvdb.get(i) + " after " + pvdb.get(i-1) + " (not alphabetical)");
                    return false;
                }
                if (equals == 0) {
                    new Logs(LogsTypes.SORTING_WARNING).out("Duplicate string, " + pvdb.get(i) + " and " + pvdb.get(i-1));
                    return false;
                }
                outputError = i;
            }
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
            System.out.println(pvdb);
            System.out.println(pvdb.get(outputError));
            System.out.println(pvdb.get(outputError-1));
        }
        return true;
    }
}