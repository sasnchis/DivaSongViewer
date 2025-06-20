package CustomExceptions;


import PVDB.PvDbUnit;
import Songs.Songs;

public class NoDifficulties extends Exception {
    private final Songs song;

    public NoDifficulties(Songs song) {
        this.song = song;
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder(song.getName() + ", id: " + song.getId());
            for (PvDbUnit pvDbUnit : song.getPvDb().getDifficulty())
                output.append(pvDbUnit.toString());
        return output.toString();
    }

    public void printError() {
        System.out.println(toString());
    }
}
