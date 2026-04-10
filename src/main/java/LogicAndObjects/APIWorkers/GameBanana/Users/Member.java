package LogicAndObjects.APIWorkers.GameBanana.Users;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class Member {
    @SerializedName("_idRow")
    private int idRow;
    @SerializedName("_sName")
    private String name;
    @SerializedName("_bIsOnline")
    private boolean isOnline;
    @SerializedName("_bHasRipe")
    private boolean hasRipe;
    @SerializedName("_sProfileUrl")
    private String profileURL;
    @SerializedName("_sAvatarUrl")
    private String avatarURL;
    @SerializedName("_aClearanceLevels")
    private ArrayList<String> clearanceLevel;
    @SerializedName("_sHdAvatarUrl")
    private String hdAvatarUrl;
    @SerializedName("_sUpicUrl")
    private String upicURL;

    public int getIdRow() {
        return idRow;
    }

    public String getName() {
        return name;
    }

    public boolean isOnline() {
        return isOnline;
    }

    public boolean isHasRipe() {
        return hasRipe;
    }

    public String getProfileURL() {
        return profileURL;
    }

    public String getAvatarURL() {
        return avatarURL;
    }

    public ArrayList<String> getClearanceLevel() {
        return clearanceLevel;
    }

    public String getHdAvatarUrl() {
        return hdAvatarUrl;
    }

    public String getUpicURL() {
        return upicURL;
    }
}
