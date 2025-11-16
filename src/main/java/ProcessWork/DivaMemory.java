package ProcessWork;

import CustomExceptions.LogsTypes;
import CustomExceptions.MemoryAccessException;
import CustomExceptions.ProcessNotFound;
import Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import Objects.Songs.Songs;
import Resourses.App.Globals;
import Utility.Logs;

import static ProcessWork.DivaSongMenuMemory.*;

public class DivaMemory extends MemoryWriteRead {

    public DivaMemory() throws MemoryAccessException, ProcessNotFound {
        super(DivaProcess.getDivaProcess());

        if (readInt(LAST_SELECT_PVID_MEM.get()) == 0) {
            LAST_SELECT_PVID_MEM.addEden();
            LAST_SELECT_SORT_MEM.addEden();
            LAST_SELECT_DIFF_LEVEL_MEM.addEden();
            LAST_SELECT_DIFF_TYPE_MEM.addEden();
        }

    }

    public void selectSort(int sortIndex) {
        if (sortIndex < 0 || sortIndex >= 20) return;
        writeInt(LAST_SELECT_SORT_MEM.get(), 1);
        writeInt(LAST_SELECT_DIFF_LEVEL_MEM.get(), sortIndex);
    }

    public void selectStart() {
        writeInt(CHANGE_SONG_SELECT.get(), 6);
        writeInt(START_CHANGE.get(), 2);
    }

    /***
     *
     * @param songId Any exists songId
     * @param diffType select diff, if doesn't exists - error
     */
    public void selectPV(int songId, int diffType) {
        if (songId <= 0) return;
        Songs song = Globals.SONG_LIST.getById(songId);
        if (song == null) {
            Logs.out(LogsTypes.INFO, "Song doesn't exist.");
            return;
        }
        if (diffType < 0 || diffType > 5)
            throw new RuntimeException("Diff doesn't exist. " + diffType + " in " + getClass());
        while (!diffHelper(song, diffType)) {
            Logs.out(LogsTypes.INFO, "Song doesn't have this difficulty " + Difficulty_3_Level.values()[diffType--]);
            if (diffType < 0) {
                Logs.out(LogsTypes.WARNING, "Can't finds difficulties for " + song);
                return;
            }
        }
        try {
            Logs.out(LogsTypes.INFO, "Selection " + diffType + " for " + song + " with " + song.getDifficulties());
        } catch (Exception e) {
            e.printStackTrace();
        }
        writeInt(LAST_SELECT_DIFF_TYPE_MEM.get(), diffType);
        writeInt(LAST_SELECT_PVID_MEM.get(), songId);
    }

    public int getLastSongId() {
        return readInt(LAST_SELECT_PVID_MEM.get());
    }

    public int getLastDiffType() {
        return readInt(LAST_SELECT_DIFF_TYPE_MEM.get());
    }

    private boolean diffHelper(Songs song, int diffType) {
        try {
            Difficulty_3_Level required = Difficulty_3_Level.values()[diffType];
            if (song.getDifficulties().containsKey(required)) return true;
        } catch (Exception e) {
            return false;
        }
        return false;
    }


}
