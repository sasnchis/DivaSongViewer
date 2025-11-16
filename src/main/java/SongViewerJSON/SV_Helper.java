package SongViewerJSON;

import DivaModManagerJSON.DMM_Mod;
import Resourses.App.Globals;

import java.util.ArrayList;
import java.util.Objects;

import Objects.Mods.Mods;

public class SV_Helper {
    public static ArrayList<SVMods> parseToSV(ArrayList<DMM_Mod> dmmModsList) {
        ArrayList<SVMods> output = new ArrayList<>();
        for (DMM_Mod dmm_mod : dmmModsList) {
            output.add(new SVMods(Objects.requireNonNull(Mods.getMod(Globals.MOD_LIST, dmm_mod.getName()))));
        }

        return output;
    }

    public static ArrayList<DMM_Mod> parseToDMM(ArrayList<SVMods> svModsList) {
        ArrayList<DMM_Mod> output = new ArrayList<>();
        for (SVMods svMod : svModsList) {
            output.add(new DMM_Mod(Objects.requireNonNull(Mods.getMod(Globals.MOD_LIST, svMod.modName))));
        }
        return output;
    }


}
