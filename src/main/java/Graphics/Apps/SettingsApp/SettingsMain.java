package Graphics.Apps.SettingsApp;

import Interfaces.Settings;

import java.util.Optional;

public enum SettingsMain implements Settings {
    DivaPath,
    DBConvertor,
    Comfy,
    Mods_DateFormat,
    ;
    private final static SettingsFile settingsFile = new SettingsFile("config.txt");
    @Override
    public String getName() {
        return this.toString();
    }

    @Override
    public String get() {
        Optional<String> out = settingsFile.get(this);

        return out.orElse("");
    }

    @Override
    public void write(String toWrite) {
        settingsFile.write(this, toWrite);
    }

    @Override
    public boolean exists() {
        return !get().equals("");
    }


}
