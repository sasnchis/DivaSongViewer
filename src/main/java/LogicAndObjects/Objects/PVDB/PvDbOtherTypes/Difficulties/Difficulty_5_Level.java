package LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties;

public enum Difficulty_5_Level {
    EDITION("edition"),
    LEVEL("level"),
    LEVEL_SORT("level_sort_index"),
    SCRIPT_FILE("script_file_name"),
    SCRIPT_FORMAT("script_format"),
    VERSION("version"),
    DIFF_LENGTH("length"),
    ATTRIBUTE_EXTRA("extra"),
    ATTRIBUTE_ORIGINAL("original"),
    ATTRIBUTE_SLIDE("slide");

    private final String pvdb;

    Difficulty_5_Level(String pvdb) {
        this.pvdb = pvdb;
    }

    public String getPvdb() {
        return pvdb;
    }

    protected static Difficulty_5_Level getDiffAttr(String str) {
        for (Difficulty_5_Level attr : Difficulty_5_Level.values()) {
            if (str.contains(attr.pvdb)) {
                return attr;
            }
        }
        return null;
    }
}
