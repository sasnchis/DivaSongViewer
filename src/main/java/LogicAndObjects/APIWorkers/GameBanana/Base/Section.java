package LogicAndObjects.APIWorkers.GameBanana.Base;

import com.google.gson.annotations.SerializedName;

public class Section {
    @SerializedName("_sModelName")
    private String modelName;
    @SerializedName("_sPluralTitle")
    private String pluralTitle;
    @SerializedName("_nItemCount")
    private int itemCount;
    @SerializedName("_nCategoryCount")
    private int categoryCount;
    @SerializedName("_sUrl")
    private String URL;
}
