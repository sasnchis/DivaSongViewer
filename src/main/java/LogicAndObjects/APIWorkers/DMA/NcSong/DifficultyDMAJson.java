package LogicAndObjects.APIWorkers.DMA.NcSong;

public class DifficultyDMAJson {
    private NcLevel arcade;
    private NcLevel console;
    private NcLevel mixed;

    public NcLevel getArcade() {
        return arcade;
    }

    public void setArcade(NcLevel arcade) {
        this.arcade = arcade;
    }

    public NcLevel getConsole() {
        return console;
    }

    public void setConsole(NcLevel console) {
        this.console = console;
    }

    public NcLevel getMixed() {
        return mixed;
    }

    public void setMixed(NcLevel mixed) {
        this.mixed = mixed;
    }
}
