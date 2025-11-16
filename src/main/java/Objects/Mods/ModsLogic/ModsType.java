package Objects.Mods.ModsLogic;

import Objects.Songs.SongLogic.SongLogic;
import Objects.Songs.Songs;
import Objects.Mods.Mods;
import Resourses.App.CustomSongList;
import Resourses.App.Globals;

import java.io.File;
import java.util.ArrayList;
import java.util.stream.Collectors;

public enum ModsType implements ModsTypePattern {

    /*
ACCESSORIES
cmnitm = main accessories
hnditm = hand item (mostly use in PV)
itmpv = item in pv

MODULES
hakitm = HAKU
kaiitm = KAITO
lenithm = LEN
lukitm = LUKA
meiitm = MEIKO
mikitm = MIKU
neritm = NERU
rinitm = RIN
sakitm = ???
tetitm = TETO

STAGES
stgns - full stage
stgpv - additional items in stage (effects or objects)
 */

    DLL(mod -> {
        File file = new File(mod.getTargetDir());
        if (file.listFiles() == null) return false;
        for (File mainFiles : file.listFiles()) {
            if (mainFiles.getName().endsWith(".dll")) { //  && !mainFiles.getName().equalsIgnoreCase("LeaderboardBlocker.dll")
                return true;
            }
        }
        return false;
    }), // COMPLETE request MAIN folder

    SONG(new ModsTypePattern() {
        @Override
        public boolean thisType(Mods mod) {
            File file = new File(mod.getTargetDir());
            File modPvDbFile = new File(file + "\\rom\\mod_pv_db.txt");
            File mdataPvDbFile = new File(file + "\\rom\\mdata_pv_db.txt");
            return modPvDbFile.exists() || mdataPvDbFile.exists(); // CHECK SONG
        }
    }), // COMPLETE request MAIN folder

    MODULE(new ModsTypePattern() {
        @Override
        public boolean thisType(Mods mod) {
            File objset = new File(mod.getTargetDir() + "\\rom\\objset"); // CHECK TEXTURES, ACCESSORIES AND MODULES
            if (objset.listFiles() == null) return false;
            for (File objsetFile : objset.listFiles()) {
                String name = objsetFile.getName();
                if (name.contains("hakitm") || name.contains("kaiitm") || name.contains("lenithm") ||
                        name.contains("lukitm") || name.contains("meiitm") || name.contains("mikitm") ||
                        name.contains("neritm") || name.contains("rinitm") || name.contains("sakitm") ||
                        name.contains("tetitm")
                ) {
                    return true;
                }
            }

            return false;
        }
    }), // COMPLETE request OBJSET folder

    ACCESSORY(new ModsTypePattern() {
        @Override
        public boolean thisType(Mods mod) {
            File objset = new File(mod.getTargetDir() + "\\rom\\objset"); // CHECK TEXTURES, ACCESSORIES AND MODULES
            if (objset.listFiles() == null) return false;
            for (File objsetFile : objset.listFiles()) {
                String name = objsetFile.getName();
                if (name.contains("cmnitm") || name.contains("hnditm") || name.contains("itmpv")) {
                    return true;
                }
            }
            return false;
        }
    }), // COMPLETE request OBJSET folder

    TEXTURE(new ModsTypePattern() {
        @Override
        public boolean thisType(Mods mod) {
            File objset = new File(mod.getTargetDir() + "\\rom\\objset"); // CHECK TEXTURES, ACCESSORIES AND MODULES
            return false;
        }
    }),

    STAGE(new ModsTypePattern() {
        @Override
        public boolean thisType(Mods mod) {
            File objset = new File(mod.getTargetDir() + "\\rom\\objset"); // CHECK TEXTURES, ACCESSORIES AND MODULES
            if (objset.listFiles() == null) return false;
            for (File objsetFile : objset.listFiles()) {
                String name = objsetFile.getName();
                if (name.contains("stgns") || name.contains("stgpv")) return true;
            }
            return false;
        }
    }), // COMPLETE request OBJSET folder

    COVER(new ModsTypePattern() {
        @Override
        public boolean thisType(Mods mod) {
            if (mod.toString().equalsIgnoreCase("EdenProject_Core")) return true;
            CustomSongList songList = new CustomSongList(SongLogic.findSongs(Globals.SONG_LIST, mod).collect(Collectors.toCollection(ArrayList::new)));
            for (Songs song : songList) {
                if (song.getPvDb().getUnits().get(0).getBase().contains("another")) {
                    return true;
                }
            }

            return false;
        }
    }),
    ;


    private final ModsTypePattern pattern;

    ModsType(ModsTypePattern pattern) throws NullPointerException {
        this.pattern = pattern;
    }

    public static ModsType getType(String toFind) {
        for (ModsType whereFind : ModsType.values()) {
            if (toFind.equals(whereFind.toString())) return whereFind;
        }
        return null;
    }


    @Override
    public boolean thisType(Mods mod) throws NullPointerException {
        return pattern.thisType(mod);
    }
}
    