package LogicAndObjects.Objects.PVDB.PvDbTypes;

import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.Difficulty;
import LogicAndObjects.Objects.PVDB.CustomEndings.*;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.AnotherSong.*;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.CHREFF.CHREFF;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Disp2D.Disp2D_Type;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric.Lyric;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Motion.Motion;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Performer.Performer;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.SABI.SABI;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.SongInfo.SongInfo;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.auth_replace_by_module.AUTH_REPLACE_BY_MODULE;
import GlobalResourses.App.MyFilter;

public enum PvDb_2_Type implements Diva_Type{
    another_song(true, new AnotherSong()),
    auth_replace_by_module(true, new AUTH_REPLACE_BY_MODULE()),
    bpm(false, PvDbTypes.POSITIVE_INTEGER), // FILTER
    chainslide_failure_name(false, CHAINSLIDE_FAILURE_NAME.getFilter()), // FILTER
    chainslide_first_name(false, CHAINSLIDE_FIRST_NAME.getFilter()), // FILTER
    chainslide_sub_name(false, CHAINSLIDE_SUB_NAME.getFilter()), // FILTER
    chainslide_success_name(false, CHAINSLIDE_SUCCESS_NAME.getFilter()), // FILTER
    chreff(true, new CHREFF()),
    date(false, PvDbTypes.DATE), // FILTER
    difficulty(true, new Difficulty()),
    disp2d(true, new Disp2D_Type()),
    hidden_timing(false, PvDbTypes.POSITIVE_DOUBLE), // FILTER
    high_speed_rate(false, PvDbTypes.POSITIVE_DOUBLE), // FILTER
    lyric(true, new Lyric()), // EN RO JP CN / TODO
    motion(true, new Motion()), // TODO
    movie_file_name(false, PvDbTypes.FOLDER), // FILTER
    movie_pv_type(false, PvDbTypes.ANY), // TODO // FILTER
    movie_surface(false, MOVIE_SURFACE_Types.getFilter()),
    performer(true, new Performer()), // TODO
    sabi(true, new SABI()),

    se_name(false, SE_NAME_Types.getFilter()), // FILTER
    slide_name(false, SE_SLIDE_NAME_Types.getFilter()), // FILTER
    slidertouch_name(false, SE_SLIDE_TOUCH_Types.getFilter()), // FILTER

    song_file_name(false, PvDbTypes.FOLDER), // FILTER
    song_name(false, PvDbTypes.ANY), // FILTER
    song_name_en(false, PvDbTypes.ENGLISH), // FILTER
    song_name_reading(false, PvDbTypes.ANY), // FILTER
    songinfo(true, new SongInfo()), // EN RO JP CN // TODO
    sudden_timing(false, PvDbTypes.POSITIVE_DOUBLE); // FILTER

    private final boolean hasSubType;
    private Diva_Type nextType;
    private MyFilter filter;

    PvDb_2_Type(boolean hasSubType, MyFilter filter) {
        this.hasSubType = hasSubType;
        if (hasSubType) throw new RuntimeException("Compile error, " +this.getClass());
        this.filter = filter;
    }

    PvDb_2_Type(boolean hasSubType, Diva_Type target) {
        this.hasSubType = hasSubType;
        if (!hasSubType) throw new RuntimeException("Compile error, " +this.getClass());
        this.nextType = target;
    }

    @Override
    public boolean check(String str) {
        return str.contains("."+this);
    }


    public boolean filter(String str) {
        if (hasSubType) return false; // TODO
        else return filter.filter(str); // END LINE
    }

    public String getPvDb() {
        return this.toString();
    }
}
