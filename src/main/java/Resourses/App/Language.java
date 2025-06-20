package Resourses.App;

public enum Language implements MyFilter {
    English(str -> str.contains("en")),
    Romadzi(str -> str.contains("ro")),
    China(str -> str.contains("cn")),
    All(str -> true),
    ;

    private final MyFilter filter;

    Language(MyFilter filter) {
        this.filter = filter;
    }

    @Override
    public boolean filter(String s) {
        return filter.filter(s);
    }

    public static Language getLang(String str) {
        for (Language lang : Language.values()) {
            if (lang.filter(str))
                return lang;
        }
        return null;
    }
}
