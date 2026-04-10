package Apps.AppLyric.Objects;

import org.tomlj.TomlTable;

import java.time.LocalTime;
public class CustomLyric {
    private LocalTime time;
    private String text;
    private Integer alignment;
    private String color;
    private Integer offset_x;
    private Integer offset_y;


    public CustomLyric(TomlTable tt) {
        time = tt.getLocalTime("time");
        text = tt.getString("text");
        try { alignment = tt.getLong("alignment").intValue(); } catch (Exception e) { alignment = null; }
        try { color =  tt.getString("color"); } catch (Exception e) { color = null; }
        try { offset_x = tt.getLong("offset_x").intValue(); } catch (Exception e) { offset_x = null; }
        try { offset_y = tt.getLong("offset_y").intValue(); } catch (Exception e) { offset_y = null; }
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Integer getAlignment() {
        return alignment;
    }

    public void setAlignment(Integer alignment) {
        this.alignment = alignment;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getOffset_x() {
        return offset_x;
    }

    public void setOffset_x(Integer offset_x) {
        this.offset_x = offset_x;
    }

    public Integer getOffset_y() {
        return offset_y;
    }

    public void setOffset_y(Integer offset_y) {
        this.offset_y = offset_y;
    }

    @Override
    public String toString() {
        StringBuilder out = new StringBuilder();
        out.append("time = ").append(time).append(", ");
        out.append("text = \"").append(text).append("\"");
        if (alignment != null) {out.append(", ").append("alignment = ").append(alignment);}
        if (color != null) {out.append(", ").append("color = \"").append(color).append("\"");}
        if (offset_x != null) {out.append(", ").append("offset_x = ").append(offset_x);}
        if (offset_y != null) {out.append(", ").append("offset_y = ").append(offset_y);}
        return out.toString();
    }
}
