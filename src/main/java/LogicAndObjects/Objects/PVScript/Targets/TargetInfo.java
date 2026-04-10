package LogicAndObjects.Objects.PVScript.Targets;

import Apps.AppPVScriptViewer.VisualTargets.DivaTarget;

import java.util.ArrayList;

public class TargetInfo {
    private final ArrayList<DivaTarget> targetList;
    public final long flyEnd;
    public final long flyStart;
    private double difference;
    private final long flyingTime;

    public TargetInfo(DivaTarget target, long time, long flyingTime) {
        targetList = new ArrayList<>();
        targetList.add(target);
        this.flyEnd = time;
        this.flyingTime = flyingTime;

        flyStart = flyEnd - (flyingTime << 1);
    }

    /**
     * @return diff between flyEnd and flyStart
     * <p>If diff calculated yet its returns instantly</p>
     */
    public double getDifference() {
        if (difference == 0) difference = (double) flyEnd-flyStart;
        return difference;
    }

    /**
     * @return list of DivaTargets on this time with this flyingTime
     */
    public ArrayList<DivaTarget> getTargetList() {
        return targetList;
    }

    public void addTarget(DivaTarget target) {
        targetList.add(target);
        for (DivaTarget tg : targetList) {
            tg.sync = true;
        }
    }

    public int targetNum() {
        return targetList.size();
    }

    public long getTime() {
        return flyEnd;
    }

    public long getFlyingTime() {
        return flyingTime;
    }


}
