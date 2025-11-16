package Objects.Mods.ModsLogic;

import CustomExceptions.LogsTypes;
import CustomExceptions.IncorrectFile;
import Utility.Logs;
import Utility.ReadersAndWriters.TxtReader;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

import static Utility.MyUtilities.strGetAfterEquals;

public class ModConfigReader extends TxtReader {

    public ModConfigReader(String pathToFile, String fileName) throws IncorrectFile {
        super(pathToFile, fileName);
        if (!isConfigFile()) throw new IncorrectFile(pathToFile + fileName + " not config file");
    }

    public ModConfigReader(File file) throws IncorrectFile {
        super(file);
        if (!isConfigFile()) throw new IncorrectFile( file.getAbsolutePath() + " not config file");
    }

    public boolean isConfigFile() {
        return file.getName().equalsIgnoreCase("config.toml");
    }

    @Override
    public String notEmpty(String s) {
        if (s.startsWith("#")) return null;
        return s;
    }

    public String getModName() {
        String s = findText("name");
        if (s == null) return "UNKNOWN";
        return removeQuotationMarks(strGetAfterEquals(s));
    }

    public Boolean getStatus() {
        String s = findText("enabled");
        s = strGetAfterEquals(s).trim();
        try {
            return Boolean.parseBoolean(s);
        } catch (Exception e) {
            Logs.out(LogsTypes.CRITICAL, "Mod " + super.file.getAbsolutePath() + " can't be enabled, hasn't line.");
            return null;
        }
    }

    public String getDescription() {
        String s = findText("description =");
        if (s == null) s =findText("description=");
        if (s == null) return "UNKNOWN";
        return removeQuotationMarks(strGetAfterEquals(s));
    }

    public String getVersion() {
        String s = findText("version =");
        if (s == null) s =findText("version=");
        if (s == null) return "UNKNOWN";
        return removeQuotationMarks(strGetAfterEquals(s));
    }

    public String getDateAsString() {
        String s = findText("date =");
        if (s == null) s =findText("date=");
        if (s == null) return "UNKNOWN";
        return removeQuotationMarks(strGetAfterEquals(s));
    }

    public String getAuthor() {
        String s = findText("author =");
        if (s == null) s =findText("author=");
        if (s == null) return "UNKNOWN";
        return removeQuotationMarks(strGetAfterEquals(s));
    }

    public String getInclude () {
        String s = findText("include =");
        if (s == null) s = findText("include=");
        if (s == null) return "UNKNOWN";
        return strGetAfterEquals(s);
    }

    private static String removeQuotationMarks(String s) {
        return s.replace("\"", "");
    }

    public boolean checker() {
        boolean checkOthers = checkAuthor() && checkModName() && checkDate() && checkStatus() && checkDescription();
        boolean checkInclude = checkInclude() == null || checkInclude();
        return checkOthers && checkInclude;
    }

    public boolean checkStatus() {
        return getStatus() != null;
    }

    public boolean checkModName() {
        return getModName().startsWith("\"") && getModName().endsWith("\"");
    }

    public boolean checkAuthor() {
        return getAuthor().startsWith("\"") && getModName().endsWith("\"");
    }

    public boolean checkDate() {
        return getDate() != null;
    }

    public boolean checkDescription() {
        return getDescription().startsWith("\"") && getModName().endsWith("\"");
    }

    public Boolean checkInclude() { // true = default [.], false = hasn't include, null - custom include
        String toCheck = getInclude().trim();
        if (toCheck.equals("[\".\"]")) return true;
        if (toCheck.startsWith("[\"") && toCheck.endsWith("\"]")) return null;
        return false;
    }

    private Calendar getDate() {
        String s = getDateAsString().trim();
        if (s.equals("UNKNOWN")) return null;
        try {
            Calendar mydate = new GregorianCalendar();
            Date thedate = new SimpleDateFormat("dd MM, yyyy", Locale.ENGLISH).parse(s);
            mydate.setTime(thedate);
            return mydate;
        } catch (Exception e) {
            return null;
        }
    }
}
