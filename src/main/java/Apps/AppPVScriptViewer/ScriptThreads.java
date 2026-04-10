package Apps.AppPVScriptViewer;

import LogicAndObjects.Interfaces.MyAction;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVCommand;
import LogicAndObjects.Objects.PVScript.PVScriptDecriptor.PVCommandType;
import LogicAndObjects.Objects.PVScript.PVScriptTimings;
import LogicAndObjects.Objects.PVScript.Targets.TargetInfo;
import LogicAndObjects.Objects.PVScript.Targets.TargetList;
import javafx.application.Platform;

import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;


public class ScriptThreads {
    private TargetList targetList;
    private long currentPosition;
    private long end;
    private ScriptBase scriptBase;
    private ArrayList<PVScriptTimings> scriptTimings;
    public static int targetFPS = 60;
    public static boolean isPaused = false;

    public ScriptThreads(ScriptBase scriptBase) {
        this.scriptBase = scriptBase;
        timer.setName("Script Timer");
        setter.setName("Script Updater");
    }

    /**
     * Timer Thread for Diva/ nanoseconds / 10 000
     */
    private final Thread timer = new Thread(() -> {
        long start;
        while (true) {
            start = System.nanoTime();
            try {
                Thread.sleep(0, 100);
            } catch (InterruptedException e) {
                return;
            }
            if (currentPosition < end)
                currentPosition += (System.nanoTime() - start) / 10000;
            ThreadPause();
        }
    });

    /**
     * Pause thread, when isPaused = true,
     * method cycled
     */
    private final void ThreadPause() {
        while (isPaused) {
            try {
                Thread.sleep(0, 10);
            } catch (InterruptedException ignored) {
            }
        }
    }

    /**
     * Updater thread
     */
    private final Thread setter = new Thread(() -> {
        while (currentPosition <= end) {
            updateTargets();
            updateLyrics();
        }
    });

    /**
     * Set current time from anywhere
     */
    public void setCurrent(long time) {
        currentPosition = time;
    }

    /**
     *  Pause timer
     */
    public static void pause() {
        isPaused = true;
    }

    /**
     * Unpause timer
     */
    public static void unpause() {
        isPaused = false;
    }
    /**
     * Update method
     *
     * <p>1. First filters the list for notes that should appear and disappear;</p>
     * filters by @currentPosition >= @flyStart && @currentPosition < @flyEnd
     * <p>2. Clear Canvas and set Notes Icons on this;</p>
     * <p>3. Calculates time ratio (kT) for @currentPosition</p>
     * <p>4. Set fly target on currentPosition, calculates via @method mathFreqNote from @class DivaTarget</p>
     * <p>5. Set note arrow rotate (uses separate Nodes for every target) and rotate with @method setTransforms</p>
     * <p>6. Add this Nodes on field</p>
     * <p>7. Just set thread for targetFPS,
     * TODO show this FPS on screen
     * </p>
     * <p>8. Update TimeSliders time</p>
     * <p></p>
     * <p>{@code @currentPosition} - currentTime from timer Thread</p>
     * <p>{@code @flyingTime} - time it takes for a note to fly from its appearance to its disappearance, equals FLYINGTIME PvCommand</p>
     * <p>{@code @flyEnd} - time, when note disappearance, equals TIME() PvCommand</p>
     * <p>{@code @flyStart} - time when the note appears on the screen and fly, equals {@code @flyEnd - (@flyingTime * 2)}</p>
     *
     */
    private void updateTargets() {
        long startFrame = System.nanoTime();
        // 1
        Collection<TargetInfo> list = targetList.parallelStream().
                filter(targetInfo ->
                        (currentPosition >= targetInfo.flyStart) && (currentPosition <= targetInfo.flyEnd)
                ).
                collect(Collectors.toList());
        // 2
        scriptBase.clear();
        scriptBase.setNotes(list);
        // 3
        list.parallelStream().forEach(targetInfo -> {
            double kT = 1 - (double) (targetInfo.flyEnd - currentPosition) / targetInfo.getDifference();
            // 4
            scriptBase.setFlyNote(targetInfo, kT);
            //5
            targetInfo.getTargetList().forEach(
                    target ->
                            Platform.runLater(() ->
                                    target.setLineRotate(kT)));
        });
        // 6
        scriptBase.setArrows(list);
        // 7
        long endFrame = System.nanoTime();
        long toSleepMillis = (1000000000 / targetFPS - (endFrame - startFrame));
        try {
            Thread.sleep(toSleepMillis / 1000000);
        } catch (Exception ignored) {
        }
        double frameTime = (double) (System.nanoTime() - startFrame) / 1000000;
        int fps = (int) (1000 / frameTime);

        // 8
        scriptBase.setTimeSlider(currentPosition);
    }

    /**
     * Update Lyrics in ScriptBase
     */
    private void updateLyrics() {
        ArrayList<PVScriptTimings> timings = scriptTimings.stream().
                filter(commandTime -> currentPosition > commandTime.getTime() && commandTime.contains(PVCommandType.Lyric))
                .collect(Collectors.toCollection(ArrayList::new));
        try {
            PVCommand lyricCommand = timings.get(timings.size() - 1).getByType(PVCommandType.Lyric).get(0);
//            System.out.println(lyricCommand);
            scriptBase.setLyrics(lyricCommand);
        } catch (Exception e) {
            scriptBase.setLyrics(null);
        }
    }


    /**
     * Set EndTime for script
     */
    public void setEnd(long l) {
        end = l;
    }

    /**
     * Set list of targets for current thread
     */
    public void setTargetList(TargetList list) {
        targetList = list;
    }

    /**
     * Set PVCommands with Time
     */
    public void setScriptTimings(ArrayList<PVScriptTimings> scriptTimings) {
        this.scriptTimings = scriptTimings;
    }

    /**
     * Start scriptThread and set methods for Forward and Backward move
     * @return boolean when thread started and false when its start early
     */
    public boolean start() {
        forward.setAction(forwardAction);
        backward.setAction(backwardAction);
        try {
            forward.start();
            backward.start();
        } catch (Exception ignored) {}

        currentPosition = 0;
        if (!timer.isAlive()) {
            timer.start();
            setter.start();
            return true;
        }
        return false;
    }

    /**
     * ShutDown all threads
     */
    public void exit() {
        try { timer.interrupt();
        } catch (Exception ignored) { }
        try { setter.interrupt();
        } catch (Exception ignored) { }
        try { forward.interrupt();
        } catch (Exception ignored) { }
        try { backward.interrupt();
        } catch (Exception ignored) { }
    }

    /**
     * Forward and Backward threads
     * With actions forwardAction and backwardAction
     */
    public MoveScriptThreadPattern forward = new MoveScriptThreadPattern("Forward thread ");
    public MoveScriptThreadPattern backward = new MoveScriptThreadPattern("Backward thread ");

    private final MyAction forwardAction = () -> {
        pause();
        if ((!forward.isPaused() && !backward.isPaused())) return;
        currentPosition += forward.getStep();
        currentPosition = Math.min(currentPosition, end);
        updateTargets();
    };

    private final MyAction backwardAction = () -> {
        pause();
        if ((!forward.isPaused() && !backward.isPaused())) return;
        currentPosition -= backward.getStep();
        currentPosition = Math.max(0, currentPosition);
        updateTargets();
    };

}
