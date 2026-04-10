package LogicAndObjects.ProcessWorker;


import LogicAndObjects.ProcessWorker.Exceptions.MemoryAccessException;
import LogicAndObjects.CustomExceptions.ProcessNotFound;
import LogicAndObjects.Objects.Mods.Mods;
import GlobalResourses.App.Globals;

import static LogicAndObjects.ProcessWorker.DivaSongMenuMemory.*;

public class DivaSongProcess {
    /**
     * @param songId select song by ID in diva
     * @param diffType select diff type (ExEx, Ex) in Diva
     * @throws ProcessNotFound
     */
    public static void changeID(int songId, int diffType) throws ProcessNotFound {
        try {
            DivaMemory divaMemory = new DivaMemory();
            if (divaMemory.readInt(CHANGE_SONG_SELECT.get()) == 6) {
                divaMemory.selectStart();
                try {
                    Thread.sleep(100);
                } catch (Exception ignored) {
                }
                divaMemory.selectPV(songId, diffType, false);
                divaMemory.selectSort(19);
                divaMemory.writeInt(CHANGE_SONG_SELECT.get(), 5);
                divaMemory.writeInt(START_CHANGE.get(), 2);
            } else {
                divaMemory.selectPV(songId, diffType, false);
                divaMemory.selectSort(19);
            }
            divaMemory.close();
        } catch (MemoryAccessException e) {
            e.printStackTrace();
        }
    }

    /**
     * METHOD FOR TESTING
     *
     * @return current song ID in diva process memory.
     * @throws ProcessNotFound  can't find DivaMegaMix.exe
     */
    public static int getCurrentSong() throws ProcessNotFound {
        try {
            DivaMemory divaMemory = new DivaMemory();
            int id = divaMemory.getLastSongId();
            divaMemory.close();
            return id;
        } catch (MemoryAccessException e) {
            e.println();
        }
        return -1;
    }

    /**
     * METHOD FOR TESTING
     *
     * @return current mod of currently selected song in diva process memory.
     * @throws ProcessNotFound  can't find DivaMegaMix.exe
     */
    public static Mods getMod() throws ProcessNotFound {
        return Globals.SONG_LIST.getByIdFirst(getCurrentSong()).getMod();
    }

    /**
     * METHOD FOR TESTING
     *
     * @return current diff type (ExEx, Ex) in diva process memory.
     * @throws ProcessNotFound  can't find DivaMegaMix.exe
     */
    public static int getDiff() throws ProcessNotFound {
        try {
            DivaMemory divaMemory = new DivaMemory();
            int lastDiffType = divaMemory.getLastDiffType();
            divaMemory.close();
            return lastDiffType;
        } catch (MemoryAccessException e) {
            e.println();
        }
        return -1;
    }
}

