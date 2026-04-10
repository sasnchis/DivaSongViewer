package LogicAndObjects.APIWorkers.GameBanana.Base;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class PreviewMediaImage {
    @SerializedName("_aImages")
    ArrayList<Icon> images;

    public ArrayList<Icon> getImages() {
        return images;
    }
}
class Icon {
    @SerializedName("_sType")
    private String type;
    @SerializedName("_sUrl")
    private String url;

    public String getType() {
        return type;
    }

    public String getUrl() {
        return url;
    }
}
