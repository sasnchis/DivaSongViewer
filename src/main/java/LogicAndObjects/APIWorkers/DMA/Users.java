package LogicAndObjects.APIWorkers.DMA;

import com.google.gson.annotations.SerializedName;

public class Users {
    private long id;
    private String name;
    private String avatar;
    @SerializedName("display_name")
    private String displayName;

    public Users(long id, String name, String avatar, String displayName) {
        this.id = id;
        this.name = name;
        this.avatar = avatar;
        this.displayName = displayName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return "\"id\": " + id + ",\n" +
                "\"name\": " + "\"" + name + "\",\n" +
                "\"avatar\": " + "\"" + avatar + "\",\n" +
                "\"display_name\": " + "\"" + displayName + "\",\n";
    }
}
