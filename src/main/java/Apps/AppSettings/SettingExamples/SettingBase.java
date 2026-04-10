package Apps.AppSettings.SettingExamples;

import Apps.AppSettings.ProgramSettings;

public class SettingBase {
    private final ProgramSettings setting;

    public SettingBase(ProgramSettings setting) {
        this.setting = setting;
    }

    public boolean validate(String s) {
        return setting.exists(s);
    }

    public void write(String to) {
        if (setting.exists(to))
            setting.save(to);
    }

    public String read() {
        return setting.get();
    }
}
