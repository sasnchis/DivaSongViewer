package Apps.AppSettings;

public class SettingsHelper {
    public static boolean BooleanChecker(String str) {
        return str != null && (str.equalsIgnoreCase("false") || str.equalsIgnoreCase("true"));
    }
}
