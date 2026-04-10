package LogicAndObjects.Objects.PVDB.Performer;

import LogicAndObjects.Objects.PVDB.PvDbUnit;
import Utility.MyUtilities;
import GlobalResourses.CustomBoolean;

import static GlobalResourses.CustomBoolean.*;

public class PerformerLogic {

    public static CustomBoolean hasPvDbPattern(PvDbUnit unit) {
        for (PerformerInfo info : PerformerInfo.values()) {
            if (unit.getBase().contains(info.getPvdb())) {
                return TRUE;
            }
            if (unit.getBase().contains("num"))
                return TRUE;
        }
        return UNKNOWN;
    }

    public static CustomBoolean isCorrectPvDb(PvDbUnit unit) {
        if (hasPvDbPattern(unit) == TRUE) {
            if (unit.getBase().contains(PerformerInfo.CHARA.getPvdb()))
                return PerformerChara.isPerformer(unit.getText()) ? TRUE : FALSE;
            if (unit.getBase().contains(PerformerInfo.TYPE.getPvdb()))
                return PerformerTypeList.isPerformerType(unit.getText()) ? TRUE : FALSE;
            if (unit.getBase().contains(PerformerInfo.PV_COSTUME.getPvdb()))
                return MyUtilities.isInteger(unit.getText()) > 0 ? TRUE : FALSE;
            if (unit.getBase().contains(PerformerInfo.SIZE.getPvdb()))
                return UNKNOWN;
            if (unit.getBase().contains("num"))
                return (MyUtilities.isInteger(unit.getText()) >= 1) && (MyUtilities.isInteger(unit.getText()) <= 6) ? TRUE : FALSE;

        }
        return UNKNOWN;
    }

    public static boolean isPerformer(PvDbUnit unit) {
        return unit.getBase().startsWith(".performer");
    }
}
