package LogicAndObjects.Objects.PVDB.Performer;


// I DON'T KNOW OF ANYTHING ELSE
public enum PerformerTypeList {
    VOCAL, // MOSTLY USE
    QUEST, // IF ITS QUEST WITH NO VOCAL
    PSEUDO_DEFAULT, // IF STANDARD COSTUME
    PSEUDO_SAME, // IF 2 MODULES HAVE SAME
    PSEUDO_SWIM_S; // IF SWIM SUIT MODULE

    public static boolean isPerformerType(String str) {
        for (PerformerTypeList type : PerformerTypeList.values()) {
            if (type.toString().equals(str))
                return true;
        }
        return false;
    }
}
