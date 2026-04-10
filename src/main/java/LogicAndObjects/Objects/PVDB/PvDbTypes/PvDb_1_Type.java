package LogicAndObjects.Objects.PVDB.PvDbTypes;

import LogicAndObjects.Objects.Songs.Songs;

public class PvDb_1_Type implements Diva_Type {
    private final Songs song;

    public PvDb_1_Type(Songs song) {
        this.song = song;
    }

    @Override
    public boolean check(String str) {
        return str.startsWith(song.getIdToString());
    }
}
