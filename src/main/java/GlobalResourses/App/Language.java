package GlobalResourses.App;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;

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

    public static Language getLangByShort(String str) {
        switch (str) {
            case "en":
                return English;
            case "ro":
                return Romadzi;
            case "cn":
                return China;
            case "all":
                return All;
            default:
                LogWorker.out(LogLevel.CRITICAL, LogType.GENERAL, Language.class, "Can't get language with name: " + str);
                return All;
//                throw new RuntimeException();
        }
    }
}
