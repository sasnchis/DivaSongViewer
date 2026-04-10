package LogicAndObjects.ConflictsAndErrorsCheckers;

import LogicAndObjects.Objects.PVDB.ModPvDb;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.DifficultyUtility;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty_3_Level;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;
import LogicAndObjects.Objects.PVDB.SongPvDb;
import LogicAndObjects.Objects.Songs.Songs;

import java.util.ArrayList;

public class UnknownSongChecker extends Checker{ // TODO

    @Override
    public ArrayList<String> check() {
        return null;
    }

    public static ArrayList<Songs> findPhantomSongs(ArrayList<Songs> songList) {
        ArrayList<Songs> output = new ArrayList<>();
        songList.forEach(song -> {
            SongPvDb pvdb = song.getPvDb();
            // Check list
            boolean hasBPM = pvdb.getPvDb(PvDb_2_Type.bpm) != null;
            boolean hasDate = pvdb.getPvDb(PvDb_2_Type.date) != null;
            boolean hasName = (pvdb.getPvDb(PvDb_2_Type.song_name) != null) || (pvdb.getPvDb(PvDb_2_Type.song_name_reading) != null);

            boolean hasAnyDiff = false;
//            boolean hasScript = pvdb.getUnits().parallelStream().anyMatch(unit -> {
//                if (unit.getText() != null)
//                    return unit.getText().contains(Difficulty_5_Level.SCRIPT_FILE.getPvdb());
//                else {
//                    Logs.out(LogsTypes.CRITICAL, "Can't find script file in " + pvdb);
//                    return false;
//                }
//            });
            for (Difficulty_3_Level diff : Difficulty_3_Level.values()) {
                if (DifficultyUtility.getDiff(pvdb, diff) != -1) {
                    hasAnyDiff = true;
                    break;
                }
            }

            if (!(
                    hasBPM
                    && hasDate
                    && hasAnyDiff
//                    && hasScript
                    && hasName)
            )
                output.add(song);
        });
        return output;
    }
}
