package LogicAndObjects.APIWorkers.GameBanana.Base;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class ModInstallers {
    @SerializedName("_idToolRow")
    private int idToolRow;
    @SerializedName("_aGameRowIds")
    private ArrayList<Integer> gameRowIds;
    @SerializedName("_sModManagerAlias")
    private String modManagerAlias;
    @SerializedName("_sInstallerName")
    private String installerName;
    @SerializedName("_idSubmitterRow")
    private int idSubmitterRow;
    @SerializedName("_sInstallerUrl")
    private String installerURL;
    @SerializedName("_sIconUrl")
    private String iconURL;

    public int getIdToolRow() {
        return idToolRow;
    }

    public ArrayList<Integer> getGameRowIds() {
        return gameRowIds;
    }

    public String getModManagerAlias() {
        return modManagerAlias;
    }

    public String getInstallerName() {
        return installerName;
    }

    public int getIdSubmitterRow() {
        return idSubmitterRow;
    }

    public String getInstallerURL() {
        return installerURL;
    }

    public String getIconURL() {
        return iconURL;
    }
}
