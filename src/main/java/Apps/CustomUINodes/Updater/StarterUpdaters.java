package Apps.CustomUINodes.Updater;

public class StarterUpdaters {
    public static Thread updater = new Thread(new Updater());
    public static void start() {
        updater.start();
    }
}
