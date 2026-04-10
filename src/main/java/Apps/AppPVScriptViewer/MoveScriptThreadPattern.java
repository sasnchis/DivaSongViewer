package Apps.AppPVScriptViewer;

import LogicAndObjects.Interfaces.MyAction;

public class MoveScriptThreadPattern extends Thread {
    private boolean pause = true;
    private int step = 1000;
    private int time = 10;

    private MyAction action;

    public MoveScriptThreadPattern() {
    }

    public MoveScriptThreadPattern(MyAction action) {
        this.action = action;
    }

    public MoveScriptThreadPattern(String name) {
        super(name);
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (!pause)
                    action.action();
                Thread.sleep(time);
            }
        } catch (Exception e) {
//            e.printStackTrace();
        }
    }

    public void setPause(boolean pause) {
        this.pause = pause;
    }

    public int getStep() {
        return step;
    }

    public void setStep(int step) {
        this.step = step;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public void setAction(MyAction forwardAction) {
        this.action = forwardAction;
    }

    public boolean isPaused() {
        return pause;
    }
}
