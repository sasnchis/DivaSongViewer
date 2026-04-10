package LogicAndObjects.CustomExceptions;


import LogicAndObjects.Objects.PVDB.PvDbUnit;
import LogicAndObjects.Objects.Songs.Songs;

public class NoDifficulties extends Exception {
    private final Songs song;

    public NoDifficulties(Songs song) {
        this.song = song;
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder(song.getName() + ", id: " + song.getId() + " from " + song.getMod());
        output.append(" | ");
            for (PvDbUnit pvDbUnit : song.getPvDb().getDifficulty())
                output.append(pvDbUnit.toString()).append(" | ");
        return output.toString();
    }

    public void printError() {
        System.out.println(toString());
    }
}
