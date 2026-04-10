package Apps.AppLyric.Exceptions;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric.Lyric;
import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Lyric.LyricWithTime;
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
            LogWorker.out(LogLevel.CRASH, LogType.PV_SCRIPT, getClass(),"Lyrics not init.", this);
            throw new RuntimeException("Lyrics not init");
        }
    }

    public LyricException() {
    }

    public LyricException(String message) {
        super(message);
    }

    public LyricException(String message, Throwable cause) {
        super(message, cause);
    }

    public LyricException(Throwable cause) {
        super(cause);
    }

    public LyricException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
