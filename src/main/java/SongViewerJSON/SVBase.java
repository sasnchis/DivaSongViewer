package SongViewerJSON;

import CustomExceptions.IncorrectFile;
import Objects.Mods.Mods;

import java.util.ArrayList;

public class SVBase {
    String lastUpdate;
    private ArrayList<SVMods> modsList;

    public ArrayList<SVMods> getModsList() {
        return modsList;
    }
    public void addMod(SVMods mod) {
        if (modsList == null) modsList = new ArrayList<>();
        modsList.add(mod);
    }
    public void addMod(Mods mod) throws IncorrectFile {
        if (modsList == null) modsList = new ArrayList<>();
        addMod(new SVMods(mod.toString(), mod.getConfig().getVersion(), mod.getConfig().getStatus()));
    }
    public void addMod(int pos, SVMods mod) {
        if (modsList == null) modsList = new ArrayList<>();
        modsList.add(pos, mod);
    }
    public void addMod(int pos, Mods mod) throws IncorrectFile {
        if (modsList == null) modsList = new ArrayList<>();
        addMod(pos, new SVMods(mod.toString(), mod.getConfig().getVersion(), mod.getConfig().getStatus()));
    }

    public String getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(String lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public void remove(SVMods mod) {
        modsList.remove(mod);
    }
    public void remove(Mods mod) {
        SVMods svMod = getMod(mod);
        if (svMod != null)
            remove(svMod);
    }
    public SVMods getMod(int pos) {
        return modsList.get(pos);
    }
    public SVMods getMod(Mods mod) {
        return modsList.parallelStream().filter(svMod -> svMod.modName.equals(mod.toString())).findFirst().orElse(null);
    }
}
