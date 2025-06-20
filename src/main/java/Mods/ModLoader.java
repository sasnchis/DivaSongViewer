package Mods;

import CustomExceptions.IncorrectFile;
import CustomExceptions.ModsNotFound;
import Folders.DivaMegaMixExe;
import Resourses.App.Globals;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ModLoader {

    public static void loader(DivaMegaMixExe divaExe) throws ModsNotFound {
        File modFolder = new File(divaExe.getFile().getParent()+"\\mods");
        System.out.println(modFolder.getPath());
        if (modFolder.exists()) {
            try {
                set_up(modFolder);
            } catch (IncorrectFile e) {
                e.printStackTrace();
                throw new RuntimeException();
            }
        } else throw new ModsNotFound();
    }

    private static void set_up(File modFolder) throws ModsNotFound, IncorrectFile {
        if (modFolder.listFiles() != null) {
            Globals.MOD_LIST = Arrays.stream(modFolder.listFiles())
                    .parallel()
                    .filter(File::isDirectory)
                    .map(file -> {
                        try {
                            return new Mods(file.getPath());
                        } catch (IncorrectFile e) {
                            e.printStackTrace();
                            return null;
                        }
                    }).collect(Collectors.toCollection(ArrayList::new));
        } else throw new ModsNotFound();
    }

    public static Stream<Mods> findMods(Collection<Mods> list, String s) {
        return list.stream()
                .parallel()
                .filter(mod -> mod.toString().toLowerCase().contains(s.toLowerCase()));
    }
}
