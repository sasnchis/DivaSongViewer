package LogicAndObjects.ProcessWorker;

import LogicAndObjects.ProcessWorker.Exceptions.DllNotFoundException;
import LogicAndObjects.ProcessWorker.Exceptions.MemoryAccessException;
import LogicAndObjects.CustomExceptions.ProcessNotFound;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import LogicAndObjects.Objects.Songs.Songs;
import GlobalResourses.App.Globals;
import com.sun.jna.Pointer;

import static LogicAndObjects.ProcessWorker.DivaSongMenuMemory.*;

public class DivaMemory extends MemoryWriteRead {
    protected Pointer newClassicBase = null;

    /**
     * @throws MemoryAccessException when can't read/write to program. "Run as Administrator" can fix this.
     * @throws ProcessNotFound when program (DivaMegaMix.exe) not found
     */
    public DivaMemory() throws MemoryAccessException, ProcessNotFound {
        super(DivaProcess.getDivaProcess());

        if (readInt(LAST_SELECT_PVID_MEM.get()) == 0) {
            LAST_SELECT_PVID_MEM.addEden();
            LAST_SELECT_SORT_MEM.addEden();
            LAST_SELECT_DIFF_LEVEL_MEM.addEden();
            LAST_SELECT_DIFF_TYPE_MEM.addEden();
        }
        String ncName = "NewClassics.dll";
        try {
            newClassicBase = getDll(ncName).getPointer();
            LogWorker.out(LogLevel.INFO, LogType.PROCESS_AND_MEMORY, getClass(), "DLL " + ncName + " found, address: " + newClassicBase);
        } catch (DllNotFoundException e) {
            LogWorker.out(LogLevel.INFO, LogType.PROCESS_AND_MEMORY, getClass(), "DLL " + ncName + " not found.");;
        }

    }

    /**
     * Select sort in game
     * For difficulty sorting - between 0 and 20
     */
    public void selectSort(int sortIndex) throws MemoryAccessException {
        if (sortIndex < 0 || sortIndex >= 20) return;
        writeInt(LAST_SELECT_SORT_MEM.get(), 1);
        writeInt(LAST_SELECT_DIFF_LEVEL_MEM.get(), sortIndex);
    }

    /**
     * Start changing song
     */
    public void selectStart() throws MemoryAccessException {
        writeInt(CHANGE_SONG_SELECT.get(), 6);
        writeInt(START_CHANGE.get(), 2);
    }

    /***
     *
     * @param songId Any exists songId
     * @param diffType select diff, if doesn't exists - error.
     *                 ExtraExtreme -> Extreme -> ... -> Easy
     */
    public void selectPV(int songId, int diffType, boolean priorityNewClassic) throws MemoryAccessException {
        if (songId <= 0) return;
        Songs song = Globals.SONG_LIST.getByIdFirst(songId);
        if (song == null) {
            LogWorker.out(LogLevel.INFO, LogType.PROCESS_AND_MEMORY, getClass(), "Song doesn't exists.");
            return;
        }
        if (diffType < 0 || diffType > 5)
            throw new RuntimeException("Diff doesn't exist. " + diffType + " in " + getClass());
        while (!diffHelper(song, diffType)) {
            LogWorker.out(LogLevel.INFO, LogType.PROCESS_AND_MEMORY, getClass(),
                    "Song doesn't have this difficulty " + Difficulty_3_Level.values()[diffType--]);
            if (diffType < 0) {
                LogWorker.out(LogLevel.WARNING, LogType.PROCESS_AND_MEMORY, getClass(), "Can't finds difficulties for " + song);
                return;
            }
        }
        try {
            LogWorker.out(LogLevel.INFO, LogType.PROCESS_AND_MEMORY, getClass(), "Selection " + diffType + " for " + song + " with " + song.getDifficulties());
        } catch (Exception ignored) { }
        writeInt(LAST_SELECT_DIFF_TYPE_MEM.get(), diffType);
        writeInt(LAST_SELECT_PVID_MEM.get(), songId);
        if (priorityNewClassic)
            changeNewClassic(1);
    }

    /**
     * Select in NewClassic.dll style of charts.
     * @param toSet 0 to Arcade style chart, 1 to Console style chart
     *              (for Mixed style - ??? - may be 2)
     */
    public void changeNewClassic(int toSet) throws MemoryAccessException {
        if (newClassicBase == null) return;
        writeInt(newClassicBase.share(NEW_CLASSIC_CHANGER.get()), toSet);

    }

    /**
     * @return last id from memory
     */
    public int getLastSongId() throws MemoryAccessException {
        return readInt(LAST_SELECT_PVID_MEM.get());
    }

    /**
     * @return last difficulty type as int from memory
     */
    public int getLastDiffType() throws MemoryAccessException {
        return readInt(LAST_SELECT_DIFF_TYPE_MEM.get());
    }

    /**
     * @return - true if parser found difficulty in song PvDb.
     */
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
