package Graphics.Updater;

public class StarterUpdaters {
    public static Thread updater = new Thread(new Updater());
    public static Thread divaPathUpdater = new Thread(new DivaPathUpdater());
    public static Thread databaseUpdater = new Thread(new DatabaseConvertorPath());

    public static void start() {
        updater.start();
        divaPathUpdater.start();
        databaseUpdater.start();
    }
}
