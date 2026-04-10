package LogicAndObjects.Objects.PVDB.CustomEndings;

import GlobalResourses.App.MyFilter;

public enum CHAINSLIDE_FAILURE_NAME {
    ;


    public static MyFilter getFilter() {
        return new MyFilter() {
            @Override
            public boolean filter(String s) {
                for (CHAINSLIDE_FAILURE_NAME type : CHAINSLIDE_FAILURE_NAME.values())
                    if (s.equalsIgnoreCase(type.toString()))
                        return true;
                return false;
            }
        };
    }


}
