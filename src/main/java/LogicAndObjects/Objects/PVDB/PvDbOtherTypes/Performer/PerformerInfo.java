package LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Performer;

public enum PerformerInfo {
    CHARA("chara"),
    PV_COSTUME("pv_costume"),
    TYPE("type"),
    SIZE("size")
    ;
    private final String pvdb;

    PerformerInfo(String pvdb) {
        this.pvdb = pvdb;
    }

    public String getPvdb() {
        return pvdb;
    }
}
