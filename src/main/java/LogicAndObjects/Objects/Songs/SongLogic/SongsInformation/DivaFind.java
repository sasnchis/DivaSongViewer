package LogicAndObjects.Objects.Songs.SongLogic.SongsInformation;

import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo_Types;
import LogicAndObjects.Objects.PVDB.PvDbTypes.PvDb_2_Type;

public enum DivaFind {
    SONG_NAME(),
    SONG_INFO(),
    MODS
    ;


    public PvDb_2_Type get() {
        switch (this) {
            case SONG_NAME:
                return PvDb_2_Type.song_name;
            case SONG_INFO:
                return PvDb_2_Type.songinfo;
            case MODS:
                return null;
            default:
                throw new RuntimeException();
        }
    }

    public SongInfo_Types getSongInfo() {
        return null;
    }
}
