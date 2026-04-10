package LogicAndObjects.APIWorkers.GameBanana.Users;

import com.google.gson.annotations.SerializedName;

public class Manager {
    @SerializedName("_sLevel")
    private String level;
    @SerializedName("_tsDateAdded")
    private long dateAdded;
    @SerializedName("_aMember")
    private Member member;

    public String getLevel() {
        return level;
    }

    public long getDateAdded() {
        return dateAdded;
    }

    public Member getMember() {
        return member;
    }
}
