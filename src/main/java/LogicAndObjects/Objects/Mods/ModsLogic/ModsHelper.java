package LogicAndObjects.Objects.Mods.ModsLogic;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.JsonAndConfigs.DivaModLoaderConfig.DivaModLoaderConfig;
import LogicAndObjects.Objects.Mods.Exceptions.ModConfigException;
import LogicAndObjects.Objects.Mods.Mods;
import GlobalResourses.App.Globals;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Stream;

public class ModsHelper {

    public static Stream<Mods> findMods(Collection<Mods> list, String toFind) {
        final String finalStr = toFind.toLowerCase();
        return list.parallelStream().filter(mods -> mods.toString().toLowerCase().contains(finalStr));
    }

    public static String getDMLPriorityError(Mods mod) {
        if (!mod.containsType(ModsType.SONG)) return "OK, Not a song mod";
        File target2d = new File(mod.getTargetDir() + "\\rom\\2d");
        if (!target2d.exists()) return "2d folder not exists";
        if (target2d.listFiles() == null) return "2d folder no files";
        ArrayList<String> spr_sel_pvtmb_list = new ArrayList<>();
        for (File file2d : target2d.listFiles()) {
            if (file2d.getName().contains("spr_sel_pvtmb") && file2d.getName().endsWith(".farc"))
                spr_sel_pvtmb_list.add(file2d.getName());
        }
        boolean containsSprSel016 = false; // SPR SEL PVTMB DML 0.16 update
        boolean containsSprSel = false; // Classic SPR SEL PVTMB

        for (String str : spr_sel_pvtmb_list) { // checking
            if (str.equalsIgnoreCase("spr_sel_pvtmb.farc"))
                containsSprSel = true;
            if (str.replace("spr_sel_pvtmb", "").length() > 6)
                containsSprSel016 = true;
        }

        if (containsSprSel && containsSprSel016) // have 2 ver with same id cause crash diva
            return "0.16 and old = crash";

        Mods MMThumbnailManager = ModsHelper.findMods(Globals.MOD_LIST, "MegaMixThumbnailManager").findFirst().orElse(null);

        if (MMThumbnailManager == null) // Manager not installed, huh
            return "ThumbnailManager not installed";
        if (containsSprSel) // Manager installed and old type
            if (mod.getPriority() > MMThumbnailManager.getPriority())
                return "OK";
            else
                return "ERROR Mod loaded before ThumbnailManager";

        if (containsSprSel016) // Manager installed and new type
            if (mod.getPriority() < MMThumbnailManager.getPriority())
                return "OK";
            else
                return "ERROR Mod loaded after ThumbnailManager";

        return "??";
    }

    public static String getDMLError(Mods mod) throws IncorrectFile, IOException, ModConfigException {
        if (DivaModLoaderConfig.getPriority(mod) != -1) // DML Loaded
            if (mod.getModConfig().getStatus()) // Mod enabled
                return "OK";
            else // Mod not enabled
                return "config off, DML on";
        else // DML not loaded
            if (mod.getModConfig().getStatus()) // Mod enabled
                return "config on, DML off";
            else // Mod not enabled
                return "OK";
    }
}
