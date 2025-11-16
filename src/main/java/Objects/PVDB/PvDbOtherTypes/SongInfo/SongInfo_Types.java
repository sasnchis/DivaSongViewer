package Objects.PVDB.PvDbOtherTypes.SongInfo;

import Objects.PVDB.PvDbTypes.Diva_Type;
import Objects.Songs.SongLogic.SongsInformation.DIVA_PARAMETER;
import Resourses.App.Language;

public enum SongInfo_Types implements DIVA_PARAMETER, Diva_Type {
    ARRANGER(),
    LYRICS(),
    MUSIC(),
    PV_EDITOR(),
    ILLUSTRATOR();


    @Override
    public boolean check(String str) {
        return str.contains(getPvdb()) && str.contains("songinfo");
    }

    public Language getLang(String str) {
        return Language.getLang(str.split("\\.")[0]);
    }

    @Override
    public String getPvdb() {
        return this.toString().toLowerCase();
    }
}
