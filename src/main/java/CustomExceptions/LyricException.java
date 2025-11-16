package CustomExceptions;

import Objects.PVDB.PvDbOtherTypes.Lyric.Lyric;
import Objects.PVDB.PvDbOtherTypes.Lyric.LyricWithTime;
import Utility.Logs;

public class LyricException extends Exception {
    private Lyric lyric;
    private LyricWithTime lyricWithTime;

    public LyricException(Lyric lyric) {
        this.lyric = lyric;
    }

    public LyricException(LyricWithTime lyricWithTime) {
        this.lyricWithTime = lyricWithTime;
    }

    public Lyric getLyric() {
        return lyric;
    }

    public LyricWithTime getLyricWithTime() {
        return lyricWithTime;
    }

    @Override
    public String toString() {
        if (lyric != null) {
            return lyric.toString();
        } else if (lyricWithTime != null) {
            return lyricWithTime.toString();
        } else {
            Logs.out(LogsTypes.CRASH, "Lyrics not init. " + getClass());
            throw new RuntimeException("Lyrics not init");
        }
    }
}
