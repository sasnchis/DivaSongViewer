package Graphics.Updater;

public class StarterUpdaters {
    public static Thread updater = new Thread(new Updater());
    public static Thread divaPathUpdater = new Thread(new DivaPathUpdater());
    public static Thread dmmUpdater = new Thread(new DMMUpdater());
    public static void start() {
        updater.start();
        divaPathUpdater.start();
        dmmUpdater.start();
    }
}
