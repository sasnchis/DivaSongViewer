package Threads;

public class ThreadStatHelper {
    private final int maxConcurrent;
    private final int activeThreads;
    private final int queuedTasks;
    private final int totalSubmitted;
    private final int totalCompleted;

    public ThreadStatHelper(int maxConcurrent, int activeThreads, int queuedTasks,
                          int totalSubmitted, int totalCompleted) {

        this.maxConcurrent = maxConcurrent;
        this.activeThreads = activeThreads;
        this.queuedTasks = queuedTasks;
        this.totalSubmitted = totalSubmitted;
        this.totalCompleted = totalCompleted;
    }

    public int getMaxConcurrent() {
        return maxConcurrent;
    }

    public int getActiveThreads() {
        return activeThreads;
    }

    public int getQueuedTasks() {
        return queuedTasks;
    }

    public int getTotalSubmitted() {
        return totalSubmitted;
    }

    public int getTotalCompleted() {
        return totalCompleted;
    }


    @Override
    public String toString() {
        return String.format("PoolStats[active=%d/%d, queued=%d, completed=%d/%d]",
                activeThreads, maxConcurrent, queuedTasks, totalCompleted, totalSubmitted);
    }
}
