package LogicAndObjects.Objects.PVDB.CustomEndings;

import GlobalResourses.App.MyFilter;

public enum SE_SLIDE_NAME_Types {
    ;
    public static MyFilter getFilter() {
        return new MyFilter() {
            @Override
            public boolean filter(String s) {
                for (SE_SLIDE_NAME_Types type : SE_SLIDE_NAME_Types.values())
                    if (s.equalsIgnoreCase(type.toString()))
                        return true;
                return false;
            }
        };
    }
}
