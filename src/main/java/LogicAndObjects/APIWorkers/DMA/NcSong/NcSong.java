package LogicAndObjects.APIWorkers.DMA.NcSong;

import java.util.ArrayList;

public class NcSong {
    private String uid;
    private int post;
    private int pv_id;
    private ArrayList<DifficultyDMAJson> difficulties;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public int getPost() {
        return post;
    }

    public void setPost(int post) {
        this.post = post;
    }

    public int getPv_id() {
        return pv_id;
    }

    public void setPv_id(int pv_id) {
        this.pv_id = pv_id;
    }

    public ArrayList<DifficultyDMAJson> getDifficulties() {
        return difficulties;
    }

    public void setDifficulties(ArrayList<DifficultyDMAJson> difficulties) {
        this.difficulties = difficulties;
    }
}
