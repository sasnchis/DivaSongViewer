package LogicAndObjects.JsonAndConfigs.DivaModManagerJSON;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;

public class DMM_Mod {
    String name;
    Boolean enabled;

    public DMM_Mod(Mods mod) {
        try {
            this.name = mod.toString();
            this.enabled = mod.getModConfig().getStatus();
//            this.selected = false;
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.SV_DML_DMM, getClass(),"Error to init DMM mod.", e);
        }
    }

    public DMM_Mod(String name, Boolean enabled) {
        this.name = name;
        this.enabled = enabled;
//        this.selected = selected;
    }
    // Deprecated in last DMM Emonoto
    public DMM_Mod(String name, Boolean enabled, Boolean selected) {
        this.name = name;
        this.enabled = enabled;
//        this.selected = selected;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("\t\t\t\t\t").append("\"").append("name").append("\"").append(": ").append("\"").append(name).append("\",\n");
        builder.append("\t\t\t\t\t").append("\"").append("enabled").append("\"").append(": ").append("\"").append(enabled).append("\",\n");
        // Deprecated in last DMM Emonoto
//        builder.append("\t\t\t\t\t").append("\"").append("selected").append("\"").append(": ").append("\"").append(selected).append("\"\n");
        return builder.toString();
    }

    public String getName() {
        return name;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    // Deprecated in last DMM Emonoto
//    public Boolean getSelected() {
//        return selected;
//    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    // Deprecated in last DMM Emonoto
//    public void setSelected(Boolean selected) {
//        this.selected = selected;
//    }
}
