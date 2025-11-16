package SongViewerJSON;

import CustomExceptions.LogsTypes;
import Objects.Mods.Mods;
import Utility.Logs;

public class SVMods {
    String modName;
    String version;
    Boolean enabled;
//    String


    public SVMods(Mods mod) {
        this.modName = mod.toString();
        try {
            this.version = mod.getConfig().getVersion();
            this.enabled = mod.getConfig().getStatus();
        } catch (Exception e) {
            e.printStackTrace();
            Logs.out(LogsTypes.CRITICAL, e.getMessage());
        }
    }

    public SVMods(String modName, String version, Boolean enabled) {
        this.modName = modName;
        this.version = version;
        this.enabled = enabled;
    }

    public String getModName() {
        return modName;
    }

    public String getVersion() {
        return version;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setModName(String modName) {
        this.modName = modName;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
}
