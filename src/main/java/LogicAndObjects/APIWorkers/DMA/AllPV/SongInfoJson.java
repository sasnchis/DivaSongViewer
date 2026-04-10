package LogicAndObjects.APIWorkers.DMA.AllPV;

import java.util.List;

public class SongInfoJson {
    private String music;
    private String illustrator;
    private String lyrics;
    private String arranger;
    private String manipulator;
    private String pv_editor;
    private String guitar_player;
    private List<ExInfo> ex_info;

    public SongInfoJson(String music, String illustrator, String lyrics, String arranger, String manipulator, String pv_editor, String guitar_player, List<ExInfo> ex_info) {
        this.music = music;
        this.illustrator = illustrator;
        this.lyrics = lyrics;
        this.arranger = arranger;
        this.manipulator = manipulator;
        this.pv_editor = pv_editor;
        this.guitar_player = guitar_player;
        this.ex_info = ex_info;
    }

    public String getMusic() {
        return music;
    }

    public void setMusic(String music) {
        this.music = music;
    }

    public String getIllustrator() {
        return illustrator;
    }

    public void setIllustrator(String illustrator) {
        this.illustrator = illustrator;
    }

    public String getLyrics() {
        return lyrics;
    }

    public void setLyrics(String lyrics) {
        this.lyrics = lyrics;
    }

    public String getArranger() {
        return arranger;
    }

    public void setArranger(String arranger) {
        this.arranger = arranger;
    }

    public String getManipulator() {
        return manipulator;
    }

    public void setManipulator(String manipulator) {
        this.manipulator = manipulator;
    }

    public String getPv_editor() {
        return pv_editor;
    }

    public void setPv_editor(String pv_editor) {
        this.pv_editor = pv_editor;
    }

    public String getGuitar_player() {
        return guitar_player;
    }

    public void setGuitar_player(String guitar_player) {
        this.guitar_player = guitar_player;
    }

    public List<ExInfo> getEx_info() {
        return ex_info;
    }

    public void setEx_info(List<ExInfo> ex_info) {
        this.ex_info = ex_info;
    }

    @Override
    public String toString() {
        return "\"music\"" + ": \"" + music + "\",\n" +
                "\"illustrator\"" + ": \"" + illustrator + "\",\n" +
                "\"lyrics\"" + ": \"" + lyrics + "\",\n" +
                "\"arranger\"" + ": \"" + arranger + "\",\n" +
                "\"manipulator\"" + ": \"" + manipulator + "\",\n" +
                "\"pv_editor\"" + ": \"" + pv_editor + "\",\n" +
                "\"guitar_player\"" + ": \"" + guitar_player + "\",\n" +
                "\"ex_info\"" + ": \"" + ex_info + "\"\n";
    }
}
