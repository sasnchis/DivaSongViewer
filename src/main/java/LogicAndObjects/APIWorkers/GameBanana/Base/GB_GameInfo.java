package LogicAndObjects.APIWorkers.GameBanana.Base;

import LogicAndObjects.APIWorkers.GameBanana.Users.Manager;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import Utility.ReadersAndWriters.TxtWriter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;

import java.io.File;
import java.util.ArrayList;

public class GB_GameInfo {
    @SerializedName("_idRow")
    private int id;
    @SerializedName("_nStatus")
    private String status;
    @SerializedName("_bIsPrivate")
    private boolean isPrivate;
    @SerializedName("_bAccessorIsSubmitter")
    private boolean accessorIsSubmitter;
    @SerializedName("_bIsTrashed")
    private boolean isTrashed;
    @SerializedName("_bIsWithheld")
    private boolean isWithheld;
    @SerializedName("_sName")
    private String name;
    @SerializedName("_tsDateModified")
    private long dateModified;
    @SerializedName("_tsDateAdded")
    private long dateAdded;
    @SerializedName("_sProfileUrl")
    private String profileURL;
    @SerializedName("_aPreviewMedia")
    private PreviewMediaImage previewMedia;
    @SerializedName("_sInitialVisibility")
    private String initialVisibility;
    @SerializedName("_bHasFiles")
    private boolean hasFiles;
    @SerializedName("_nSubscriberCount")
    private int subCount;
    @SerializedName("_sAbbreviation")
    private String abbreviation;
    @SerializedName("_sHomepage")
    private String homepage;
    @SerializedName("_dsReleaseDate")
    private String releaseDate;
    @SerializedName("_bShowRipePromo")
    private boolean showRipePromo;
    @SerializedName("_bFollowLinks")
    private boolean followLinks;
    @SerializedName("_aModInstallers")
    private ArrayList<ModInstallers> modInstallers;
    @SerializedName("_sWelcomeMessage")
    private String welcomeMessage;
    @SerializedName("_aManagers")
    private ArrayList<Manager> managers;
    @SerializedName("_aSections")
    private ArrayList<Section> sections;
    @SerializedName("_aModRootCategories")
    private ArrayList<ModRootCategory> modRootCategories;
    @SerializedName("_bIsApproved")
    private boolean isApproved;

    public int getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public boolean isPrivate() {
        return isPrivate;
    }

    public boolean isAccessorIsSubmitter() {
        return accessorIsSubmitter;
    }

    public boolean isTrashed() {
        return isTrashed;
    }

    public boolean isWithheld() {
        return isWithheld;
    }

    public String getName() {
        return name;
    }

    public long getDateModified() {
        return dateModified;
    }

    public long getDateAdded() {
        return dateAdded;
    }

    public String getProfileURL() {
        return profileURL;
    }

    public PreviewMediaImage getPreviewMedia() {
        return previewMedia;
    }

    public String getInitialVisibility() {
        return initialVisibility;
    }

    public boolean isHasFiles() {
        return hasFiles;
    }

    public int getSubCount() {
        return subCount;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public String getHomepage() {
        return homepage;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public boolean isShowRipePromo() {
        return showRipePromo;
    }

    public boolean isFollowLinks() {
        return followLinks;
    }

    public ArrayList<ModInstallers> getModInstallers() {
        return modInstallers;
    }

    public String getWelcomeMessage() {
        return welcomeMessage;
    }

    public ArrayList<Manager> getManagers() {
        return managers;
    }

    public ArrayList<Section> getSections() {
        return sections;
    }

    public ArrayList<ModRootCategory> getModRootCategories() {
        return modRootCategories;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public static GB_GameInfo parse(String json) {
        try {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            return gson.fromJson(json, GB_GameInfo.class);
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.API_GAME_BANANA, GB_GameInfo.class, "Can't get GameInfo with Gamebanana API.", e);
        }
        return null;
    }

    public static void serialize(GB_GameInfo gameInfo, String pathTo) {
        try {
            TxtWriter writer = new TxtWriter(new File(pathTo));
            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .serializeNulls()
                    .create();
            writer.writingToFile(gson.toJson(gameInfo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
