package Objects.PVScript;

public class ScriptTime {
    public final int h;
    public final int min;
    public final int sec;
    public final int nanosec;

    /**
     * @param time transforms to HH:MM:SS.nano
     */
    public ScriptTime(long time) {
        nanosec = (int) (time % 100000);
        time -= nanosec;
        time /= 100000;
        h = (int) (time / 3600);
        time -= h*3600;
        min = (int) (time/60);
        time -= min*60;
        sec = (int) time;
    }
    /**
     * @return as HH:MM:SS.nanos
     */
    @Override
    public String toString() {
        String hours = h < 10 ? "0" + h : ""+h;
        String minutes = min < 10 ? "0" + min : ""+min;
        String seconds = sec < 10 ? "0" + sec : ""+sec;
        String nanoseconds = "" +nanosec;
        if (nanosec < 10000) nanoseconds = "0".repeat(5-nanoseconds.length())+nanosec;
        nanoseconds = nanoseconds + "0".repeat(5-nanoseconds.length());
        return hours + ":" + minutes + ":" + seconds + "." + nanoseconds;
    }
    /**
     * @return seconds without nanos
     */
    public int asSeconds() {
        return h*3600+min*60+sec;
    }
    /**
     * @return MM:SS style
     */
    public String getMinSec() {
        String seconds = sec < 10 ? "0" + sec : ""+sec;
        String minutes = (h*60+min) < 10 ? "0" + (h*60+min) : ""+(h*60+min);
        return minutes+":"+seconds;
    }
}
