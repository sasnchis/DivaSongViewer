package LogicAndObjects.APIWorkers.DMA.PVs;

import LogicAndObjects.APIWorkers.DMA.AllPV.SongInfoJson;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class UploadedPVs {
    private String uid;
    private int post;
    private int id;
    private String name;
    private String name_en;
    private SongInfoJson song_info;
    private SongInfoJson song_info_en;
    @SerializedName("levels")
    private List<String> difficulties;

    public UploadedPVs(String uid, int post, int id, String name, String name_en, SongInfoJson song_info, SongInfoJson song_info_en, List<String> difficulties) {
        this.uid = uid;
        this.post = post;
        this.id = id;
        this.name = name;
        this.name_en = name_en;
        this.song_info = song_info;
        this.song_info_en = song_info_en;
        this.difficulties = difficulties;
    }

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName_en() {
        return name_en;
    }

    public void setName_en(String name_en) {
        this.name_en = name_en;
    }

    public SongInfoJson getSong_info() {
        return song_info;
    }

    public void setSong_info(SongInfoJson song_info) {
        this.song_info = song_info;
    }

    public SongInfoJson getSong_info_en() {
        return song_info_en;
    }

    public void setSong_info_en(SongInfoJson song_info_en) {
        this.song_info_en = song_info_en;
    }

    public List<String> getDifficulties() {
        return difficulties;
    }

    public void setDifficulties(List<String> difficulties) {
        this.difficulties = difficulties;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("\"uid\"").append(": ").append("\"").append(uid).append("\",");
        builder.append("\"post\"").append(": ").append(post).append(",");
        builder.append("\"id\"").append(": ").append(id).append(",");
        builder.append("\"name\"").append(": ").append("\"").append(name).append("\",");
        builder.append("\"name_en\"").append(": ").append("\"").append(name_en).append("\",");
        builder.append("\"song_info\"").append(": ").append("{\n").append(song_info).append("},");
        builder.append("\"song_info_en\"").append(": ").append("{\n").append(song_info_en).append("},");
        builder.append("\"levels\"").append(": ").append("[\n");
        difficulties.forEach(diff -> {
            builder.append(diff);
            if (diff != difficulties.get(difficulties.size()-1))
                builder.append(",");
            builder.append("\n");
        });
        builder.append("]");
        return builder.toString();
    }
}
