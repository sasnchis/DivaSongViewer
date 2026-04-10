package LogicAndObjects.JsonAndConfigs;

import LogicAndObjects.JsonAndConfigs.Helpers.DMMJsonToMods;
import LogicAndObjects.JsonAndConfigs.Helpers.SVJsonToMods;

public class TesterJson {
    public static void main(String[] args) {
        System.out.println("DMM parser");
        String path = "F:\\SteamLibrary\\steamapps\\common\\Hatsune Miku Project DIVA Mega Mix Plus\\Config.json";
        System.out.println(
                DMMJsonToMods.parse(path)
        );

        System.out.println("SongViewer parser");
        System.out.println(SVJsonToMods.parse());
    }
}
