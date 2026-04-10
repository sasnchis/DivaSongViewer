package LogicAndObjects.Objects.PVDB.CustomEndings;

public enum PVBRANCH_SUCCESS_SE_NAME_Types {
    ;
    public static boolean isSuccessSeName(String str) {
        for (PVBRANCH_SUCCESS_SE_NAME_Types type : PVBRANCH_SUCCESS_SE_NAME_Types.values()) {
            if (str.equals(type.toString()))
                return true;
        }
        return false;
    }
}
