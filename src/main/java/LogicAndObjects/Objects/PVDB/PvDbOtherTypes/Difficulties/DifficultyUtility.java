package LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.ModPvDb;
import LogicAndObjects.Objects.PVDB.PvDbUnit;
import LogicAndObjects.Objects.PVDB.SongPvDb;
import Utility.MyUtilities;

public class DifficultyUtility {
    public static double getDiff(SongPvDb pvdb, Difficulty_3_Level diff) {
        for (PvDbUnit pvDbUnit : pvdb.getDifficulty()) {
            if (pvDbUnit.getBase().contains(diff.getPvdb())
                    && pvDbUnit.getBase().contains(Difficulty_5_Level.LEVEL.getPvdb())) {
                return toDouble(pvDbUnit.getText());
            }
        }

        return -1;
    }

    public static double toDouble(String diff) {
        String diff2 = diff;
        try {
            if (diff2 != null) {
                if (diff2.contains("="))
                    diff2 = MyUtilities.strGetAfterEquals(diff2);
                diff2 = diff2.substring(6);
                String[] getter = diff2.split("_");
                if (getter.length == 0 || getter.length > 2) return -1;
                double out = MyUtilities.toDouble(getter[0]) + MyUtilities.toDouble(getter[1]) / 10;
                if (out < 0 || out > 20) return -1;
                return out;
            }
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.PVDB, DifficultyUtility.class, "Can't get diff for " + diff);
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
