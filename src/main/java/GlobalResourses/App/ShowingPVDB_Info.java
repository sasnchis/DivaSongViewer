package GlobalResourses.App;

public enum ShowingPVDB_Info {
    All(str -> true),
    AnotherSong(str -> str.contains(".another_song.")),
    Difficulties(str -> str.contains(".difficulty.")),
    Lyric(str -> str.contains(".lyric.") || str.contains(".lyric_")),
    Motions(str -> str.contains(".motion.")),
    Performer(str -> str.contains(".performer.")),
    SongInfo(str -> str.contains(".songinfo")),
    StageParam(str -> str.contains(".stage_param.")),
    OsageInit(str -> str.contains(".osage_init.")),
    Other(str -> !(
            str.contains(".another_song.") &&
            str.contains(".difficulty.") &&
            str.contains(".lyric.") &&
            str.contains(".motion.") &&
            str.contains(".performer.") &&
            str.contains(".songinfo")));

    private final MyFilter filter;

    ShowingPVDB_Info(MyFilter filter) {
        this.filter = filter;
    }

    public boolean filter(String str) {
        return filter.filter(str);
    }
}
