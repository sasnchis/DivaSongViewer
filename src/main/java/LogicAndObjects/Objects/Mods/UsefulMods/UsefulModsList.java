package LogicAndObjects.Objects.Mods.UsefulMods;

import Apps.AppLyric.GUI.LyricApp;
import GlobalResourses.App.Globals;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsHelper;

import java.util.function.Supplier;

public enum UsefulModsList {
    LyricsPatch("Allows lyrics to be longer than the hardcoded 75 character limit and also implements newlines in Lyrics using '\\n'.",
            "https://gamebanana.com/mods/414986",
            () -> ModsHelper.findMods(Globals.MOD_LIST, "LyricsPatch").findFirst().orElse(null)),
    ExPatch("Unlocks Extreme and Extra-Extreme without having to beat the Hard charts first.",
            "https://divamodarchive.com/post/371",
            () -> ModsHelper.findMods(Globals.MOD_LIST, "ExPatch").findFirst().orElse(null)),
    FutureToneCustomization("This mod makes the Customization menu and module sprites use the Visual Setting style chosen in your save file or song select instead of solely using the Mega Mix style.",
            "https://divamodarchive.com/post/266",
            () -> ModsHelper.findMods(Globals.MOD_LIST, "Future Tone Customization").findFirst().orElse(null)
            ),

    ;

    private Mods mod;
    private final String info;
    private final String link;
    private final Supplier<Mods> findAction;

    UsefulModsList(String info, String link, Supplier<Mods> findAction) {
        this.info = info;
        this.link = link;
        this.findAction = findAction;
    }

    public boolean hasMod() {
        return getMod() != null;
    }

    public String getName() {
        return this.toString();
    }

    public Mods getMod() {
        return mod;
    }

    public String getInfo() {
        return info;
    }

    public String getLink() {
        return link;
    }

    public void check() {
        mod = findAction.get();
        if (mod != null)
            LogWorker.out(LogLevel.INFO, LogType.LYRIC, LyricApp.class, "LyricsPatch was found.");
        else
            LogWorker.out(LogLevel.INFO, LogType.LYRIC, LyricApp.class, "LyricPatch wasn't found.");
    }
}
