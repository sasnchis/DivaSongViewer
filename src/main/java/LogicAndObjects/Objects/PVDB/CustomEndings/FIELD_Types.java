package LogicAndObjects.Objects.PVDB.CustomEndings;

import LogicAndObjects.Objects.Songs.SongLogic.SongsInformation.DIVA_PARAMETER;

public enum FIELD_Types implements DIVA_PARAMETER {
    auth_3d_frame_list("auth_3d_frame_list"),
    auth_3d_list("auth_3d_list"),
    stage("stage"),
    aet_front("aet_front"),
    aet_id_front("aet_id_front"),
    aet_front_low("aet_front_low")
    ;
    private final String pvdb;

    FIELD_Types(String pvdb) {
        this.pvdb = pvdb;
    }

    public static boolean isFieldTypes(String str) {
        for (FIELD_Types type : FIELD_Types.values()) {
            if (str.equals(type.toString()))
                return true;
        }
        return false;
    }

    @Override
    public String getPvdb() {
        return pvdb;
    }
}
