package Main;

import Graphics.Apps.Main.UI_Base;
import Mods.ThreadModsLoader;
import Songs.ThreadSongLoader;


public class Starter {
    public static Thread modsListThread = new Thread(new ThreadModsLoader());
    public static Thread songListThread = new Thread(new ThreadSongLoader());

    public static void main(String[] args) {
        modsListThread.setName("ModsThread");
        songListThread.setName("SongThread");
        modsListThread.start();
        songListThread.start();
        UI_Base.StartFX();
    }


}
