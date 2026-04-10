package LogicAndObjects.Objects.PVDB.CustomEndings;

import GlobalResourses.App.MyFilter;

public enum CHAINSLIDE_SUB_NAME {
    ;

    public static MyFilter getFilter() {
        return new MyFilter() {
            @Override
            public boolean filter(String s) {
                for (CHAINSLIDE_SUB_NAME type : CHAINSLIDE_SUB_NAME.values())
                    if (s.equalsIgnoreCase(type.toString()))
                        return true;
                return false;
            }
        };
    }
}
