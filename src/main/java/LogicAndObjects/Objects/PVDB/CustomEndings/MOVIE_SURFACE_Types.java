package LogicAndObjects.Objects.PVDB.CustomEndings;

import GlobalResourses.App.MyFilter;

public enum MOVIE_SURFACE_Types {
    ONLY,
    BACK,
    FRONT;

    public static MyFilter getFilter() {
        return new MyFilter() {
            @Override
            public boolean filter(String s) {
                for (MOVIE_SURFACE_Types type : MOVIE_SURFACE_Types.values())
                    if (s.equalsIgnoreCase(type.toString()))
                        return true;
                return false;
            }
        };
    }
}
