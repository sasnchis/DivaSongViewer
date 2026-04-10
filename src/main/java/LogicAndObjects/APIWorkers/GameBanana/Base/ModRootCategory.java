package LogicAndObjects.APIWorkers.GameBanana.Base;

import com.google.gson.annotations.SerializedName;

public class ModRootCategory {
    @SerializedName("_idRow")
    private int idRow;
    @SerializedName("_sName")
    private String name;
    @SerializedName("_nItemCount")
    private int itemCount;
    @SerializedName("_nCategoryCount")
    private int categoryCount;
    @SerializedName("_sUrl")
    private String URL;
    @SerializedName("_sIconUrl")
    private String iconURL;
}
