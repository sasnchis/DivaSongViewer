package ProcessWork;


import CustomExceptions.MemoryAccessException;
import CustomExceptions.ProcessNotFound;
import Objects.Mods.Mods;
import Resourses.App.Globals;

import static ProcessWork.DivaSongMenuMemory.*;

public class DivaSongProcess {
    public static void changeID(int songId, int diffLevel) throws ProcessNotFound {
        try {
            DivaMemory divaMemory = new DivaMemory();
            if (divaMemory.readInt(CHANGE_SONG_SELECT.get()) == 6) {
                divaMemory.selectStart();
                try {
                    Thread.sleep(100);
                } catch (Exception ignored) {
                }
                divaMemory.selectPV(songId, diffLevel);
                divaMemory.selectSort(19);
                divaMemory.writeInt(CHANGE_SONG_SELECT.get(), 5);
                divaMemory.writeInt(START_CHANGE.get(), 2);
            } else {
                divaMemory.selectPV(songId, diffLevel);
                divaMemory.selectSort(19);
            }
            divaMemory.close();
        } catch (MemoryAccessException e) {
            e.println();
        }
    }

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

    public static Mods getMod() throws ProcessNotFound {
        return Globals.SONG_LIST.getById(getCurrentSong()).getMod();
    }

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

