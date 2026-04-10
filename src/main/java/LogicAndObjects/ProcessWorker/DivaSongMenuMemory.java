package LogicAndObjects.ProcessWorker;

public enum DivaSongMenuMemory {
    CHANGE_SONG_SELECT(0xCC61098),
    START_CHANGE(0xCC610A0),
    LAST_SELECT_PVID_MEM(0x12B6350),
    LAST_SELECT_SORT_MEM(0x12B6354),
    LAST_SELECT_DIFF_LEVEL_MEM(0x12B635C),
    EDEN_OFFSET_MEM(0x105F460),
    LAST_SELECT_DIFF_TYPE_MEM(0x12B634C),
    NEW_CLASSIC_CHANGER(0x114F80),
    ;
    private long memory;

    DivaSongMenuMemory(long memory) {
        this.memory = memory;
    }

    public long get() {
        return memory;
    }

    public void addEden() {
        this.memory += EDEN_OFFSET_MEM.memory;
    }

}
