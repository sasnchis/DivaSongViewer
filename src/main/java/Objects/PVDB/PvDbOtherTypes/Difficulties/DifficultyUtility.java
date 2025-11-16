package Objects.PVDB.PvDbOtherTypes.Difficulties;

import Objects.PVDB.PVDB;
import Objects.PVDB.PvDbUnit;
import Utility.MyUtilities;

public class DifficultyUtility {
    public static double getDiff(PVDB pvdb, Difficulty_3_Level diff) {
        for (PvDbUnit pvDbUnit : pvdb.getDifficulty()) {
            if (pvDbUnit.getBase().contains(diff.getPvdb())
                    && pvDbUnit.getBase().contains(Difficulty_5_Level.LEVEL.getPvdb())) {
                return toDouble(pvDbUnit.getText());
            }
        }

        return -1;
    }

    public static double toDouble(String diff) {
        if (diff != null) {
            if (diff.contains("="))
                diff = MyUtilities.strGetAfterEquals(diff);
            diff = diff.substring(6);
            String[] getter = diff.split("_");
            if (getter.length == 0 || getter.length > 2) return -1;
            double out = MyUtilities.toDouble(getter[0]) + MyUtilities.toDouble(getter[1]) / 10;
            if (out < 0 || out > 20) return -1;
            return out;
        }
        return -1;
    }

    public static String fromDouble(double i) {
        int integer = (int) i;
        int fractal = (int) (i * 10 - integer * 10);
        String output = "";
        if (integer >= 0 && integer < 10) {
            output += "PV_LV_0";
        } else {
            output += "PV_LV_";
        }
        output += integer + "_" + fractal;
        return output;
    }

    public static boolean isDiff(String str) {
        return str.contains(".difficulty");
    }

    public static Difficulty_5_Level getDiffAttr(String str) {
        if (!isDiff(str)) return null;
        return Difficulty_5_Level.getDiffAttr(str);
    }
}
