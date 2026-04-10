package LogicAndObjects.Objects.Songs;


import LogicAndObjects.ConflictsAndErrorsCheckers.UnknownSongChecker;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import GlobalResourses.App.CustomSongList;
import LogicAndObjects.Objects.PVDB.ModPvDb;
import LogicAndObjects.Objects.PVDB.SongPvDb;
import Utility.MyUtilities;
import GlobalResourses.App.Globals;
import LogicAndObjects.Objects.Mods.Mods;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;


public class SongLoader {
    public static int getSongId(String str) throws StringIndexOutOfBoundsException {
        return MyUtilities.isInteger(str.substring(0, str.indexOf(".")).substring(3));
    }

    public static CustomSongList loadAll(Collection<Mods> modsList) {
        CustomSongList output = new CustomSongList();
        // Converting and load PVDB of Mod
        ArrayList<ModPvDb> modPvDbList = Globals.MOD_LIST.parallelStream()
                .map(mod -> {
                    try {
                        return new ModPvDb(mod);
                    } catch (IncorrectFile e) {
                        return null;
                    }
                }).filter(Objects::nonNull)
                .collect(Collectors.toCollection(ArrayList::new));
        // TaskManager
        ArrayList<CompletableFuture<CustomSongList>> taskList = modPvDbList.stream()
                .map(modPvDb ->
                        CompletableFuture.supplyAsync(modPvDb::loadSongs))
                .collect(Collectors.toCollection(ArrayList::new));


        CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                taskList.toArray(new CompletableFuture[0])
        );
//
        CompletableFuture<List<CustomSongList>> allSongsTasks = allFutures.thenApply(t ->
                taskList.stream()
                        .map(CompletableFuture::join)
                        .collect(Collectors.toList()));
        try {
            try {
                while (!allSongsTasks.isDone()) {
                    Thread.sleep(10);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            Thread.sleep(10);
            if (allSongsTasks.isDone()) {
                List<CustomSongList> list = allSongsTasks.join();
                for (CustomSongList csl : list) {
                    output.addAll(csl);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        output.forEach(song -> {
           if (song.getPvDb().getUnits() == null)
               System.out.println(song.getMod());
        });
// OLD LOADER
//                for (Mods mod : modsList) {
//                SongLoader songLoader = new SongLoader(mod);
//                for (Songs song : songLoader.loadMod()) {
//                    PVDB pvdb = new PVDB(mod);
//                    Songs checkedSong = output.getByIdFirst(song.getId());
//                    if (checkedSong == null || !checkedSong.getMod().equals(mod)) {
//                        song.setPvdb(pvdb);
//                        song.getPvDb().loadPVDB(song);
//                        output.add(song);
//                    }
//                }
        //        }

        return output;
    }


    public static SongPvDb reloadPvDb(ModPvDb mod, Songs toUpdate) throws IncorrectFile {
//        return new SongPvDb(mod, toUpdate);
        return null;
    }

    /**
     * Delete all songs, which doesn't have necessary lines
     */
    public static List<Songs> deleteFantomSongs(ArrayList<Songs> songList) {
        ArrayList<Songs> output = new ArrayList<>(Globals.SONG_LIST);
//        Globals.SONG_LIST.removeAll(UnknownSongChecker.findPhantomSongs(songList))
        output.removeAll(UnknownSongChecker.findPhantomSongs(songList));
        return output;
    }
}
