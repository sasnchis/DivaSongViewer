package LogicAndObjects.Objects.PVDB.Performer;


// DO NOT CHANGE
public enum PerformerChara {
    MIK("Hatsune Miku"),
    RIN("Kagamine Rin"),
    LEN("Kagamine Len"),
    LUK("Megurine Luka"),
    KAI("KAITO"),
    MEI("MEIKO"),
    HAK("Yowane Haku"),
    NER("Akita Neru"),
    SAK("Sakine Meiko"),
    TET("Kasane Teto");

    private final String fullName;

    PerformerChara(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName;
    }

    public static boolean isPerformer(String s) {
        for (PerformerChara chara : PerformerChara.values()) {
            if (chara.toString().equals(s))
                return true;
        }
        return false;
    }
}
