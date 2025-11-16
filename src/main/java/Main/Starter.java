package Main;

import ProcessWork.ThreadCheckerCurrentPVID;
import Graphics.Apps.Main.UI_Base;
import Objects.Mods.ThreadModsLoader;
import Objects.Songs.ThreadSongLoader;


public class Starter {
    public static Thread modsListThread = new Thread(new ThreadModsLoader());
    public static Thread songListThread = new Thread(new ThreadSongLoader());
    public static Thread checkerIDThread = new Thread(new ThreadCheckerCurrentPVID());

    public static void main(String[] args) {
//        Settings.init();
        modsListThread.setName("ModsThread");
        songListThread.setName("SongThread");
        modsListThread.start();
        songListThread.start();
//        checkerIDThread.start();
        UI_Base.StartFX();
    }


}
