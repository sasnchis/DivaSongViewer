package LogicAndObjects.APIWorkers.DMA.PVs;

import com.google.gson.annotations.SerializedName;

public class ReservedPVs {
    private int id;
    private long user;
    @SerializedName("reservation_type")
    private String reservationType;
    private String time;
    private String label;

    public ReservedPVs(int id, long user, String reservationType, String time, String label) {
        this.id = id;
        this.user = user;
        this.reservationType = reservationType;
        this.time = time;
        this.label = label;
    }

    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public String getReservationType() {
        return reservationType;
    }

    public String getTime() {
        return time;
    }

    public long getUser() {
        return user;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setReservationType(String reservationType) {
        this.reservationType = reservationType;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setUser(long user) {
        this.user = user;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("\"id\"").append(": ").append(id).append(",\n");
        builder.append("\"user\"").append(": ").append(user).append(",\n");
        builder.append("\"reservation_type\"").append(": ").append("\"").append(reservationType).append("\"").append(",\n");
        builder.append("\"time\"").append(": ").append("\"").append(time).append("\"").append(",\n");
        builder.append("\"label\"").append(": ").append("\"").append(label).append("\"").append("\n");
        return builder.toString();
    }
}
