package LogicAndObjects.JsonAndConfigs.ModsJson;

import java.util.ArrayList;
import java.util.List;

public class ModsJsonList {
    private List<ModsJson> modList;

    public ModsJsonList() {
        modList = new ArrayList<>();
    }

    public ModsJsonList(List<ModsJson> modList) {
        this.modList = modList;
    }

    public List<ModsJson> getModList() {
        return modList;
    }

    public void setModList(List<ModsJson> modList) {
        this.modList = modList;
    }
    public void addItem(ModsJson modsJson) {
        modList.add(modsJson);
    }
    public void addItem(int index, ModsJson modsJson) {
        modList.add(index, modsJson);
    }
    public boolean removeItem(String name) {
        return modList.removeIf(item -> item.getName().equals(name));
    }
    public ModsJson findItem(String name) {
        return modList.stream().filter(item -> item.getName().equals(name))
                .findFirst().orElse(null);
    }

    @Override
    public String toString() {
        return "ModsJsonList {" +
                "modList=" + modList +
                '}';
    }
}
