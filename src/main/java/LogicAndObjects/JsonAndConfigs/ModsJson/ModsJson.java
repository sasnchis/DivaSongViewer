package LogicAndObjects.JsonAndConfigs.ModsJson;

import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;

public class ModsJson {
    private String name;
    private boolean enabled;
    private String version;
    private String lastUpdate;

    public ModsJson(String name, boolean enabled, String version, String lastUpdate) {
        this.name = name;
        this.enabled = enabled;
        this.version = version;
        this.lastUpdate = lastUpdate;
    }

    public ModsJson(Mods mod) {
        try {
            this.name = mod.getName();
            this.enabled = mod.getModConfig().getStatus();
            this.version = mod.getModConfig().getVersion();
            this.lastUpdate = ModsJsonFile.formatter.format(mod.getLastModified());
        } catch (Exception e) {
            LogWorker.out(LogLevel.CRITICAL, LogType.MODS, getClass(), "Can't create ModsJson object.", e);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    @Override
    public String toString() {
        return "name='" + name + "'";
    }
}
