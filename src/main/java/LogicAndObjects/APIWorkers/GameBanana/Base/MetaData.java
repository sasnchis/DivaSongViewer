package LogicAndObjects.APIWorkers.GameBanana.Base;

import com.google.gson.annotations.SerializedName;

public class MetaData {
    @SerializedName("_nRecordCount")
    private long numberRecordCount;
    @SerializedName("_nPerpage")
    private int numberPerPage;
    @SerializedName("_bIsComplete")
    private boolean isComplete;

    public long getNumberRecordCount() {
        return numberRecordCount;
    }

    public int getNumberPerPage() {
        return numberPerPage;
    }

    public boolean isComplete() {
        return isComplete;
    }
}
