package LogicAndObjects.ProcessWorker;

public enum NewClassicStyles {
    /**
     * For ARCADE style set 0
     * For CONSOLE style set 1
     * For MIXED style set 2 (not tested, but checked in memory)
     */
    ARCADE,
    CONSOLE,
    MIXED;

    public int get() {
        return this.ordinal();
    }
}
