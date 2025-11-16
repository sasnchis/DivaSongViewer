package Objects.PVDB;

import CustomExceptions.PvDbNotFound;
import Utility.MyUtilities;

public class PvDbUnit {
    private final String full;
    private final String pvId;
    private final String base;
    private String text;

    public PvDbUnit(String s) throws PvDbNotFound {
        if (!s.contains(".")) throw new PvDbNotFound("Can't split pvdb string: " + s);
        full = s;
        pvId = s.split("\\.")[0];
        text = MyUtilities.strGetAfterEquals(s);
        base = getSecondType(s);
    }

    public static String getSecondType(String str) {
        return str.substring(str.indexOf(".")).split("=")[0];
    }

    public String getPvId() {
        return pvId;
    }

    public String getBase() {
        return base;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return pvId+base+"="+text;
    }

    public String getFull() {
        return full;
    }
}
