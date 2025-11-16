package ErrorChecker.Checker;

import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Folders.BinFile;
import Folders.XmlFile;
import Objects.Mods.Mods;
import Objects.Mods.ModsLogic.ModsType;
import Objects.Songs.Songs;
import SPRDB.SprDbGetterWriter;
import SPRDB.XMLObjects.SpriteDatabase;
import Utility.Logs;
import jakarta.xml.bind.JAXBException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

public class SprError {
    public static void startCheck(Collection<Mods> mods) {
        HashMap<HashSet<String>, Mods> errorCheck = new HashMap<>();
        for (Mods mod : mods) {
            if (!(mod.containsType(ModsType.SONG) || mod.containsType(ModsType.MODULE))) continue;
            Logs.out(LogsTypes.INFO_CHECKER, "Mod \"" + mod + "\" getting...");
            try {
                HashSet<String> toAdd = checkConflictMod(mod);
                errorCheck.put(toAdd, mod);
            } catch (JAXBException | IncorrectFile e) {
                Logs.out(LogsTypes.SPR_DB_WARNING, "Error to read xml/bin from " + mod + ", error: " + e);
                e.printStackTrace();
            } catch (IOException ioe) {
                ioe.printStackTrace();
            } catch (NullPointerException ignored) {
            }
        }
        HashSet<String> IDs = new HashSet<>();
        errorCheck.forEach((idList, mod) -> {
            IDs.addAll(idList);
        });

        for (String id : IDs) {
            HashSet<Mods> duplicateMods = new HashSet<>();
            errorCheck.forEach((idList, mod) -> {
                if (idList.contains(id)) duplicateMods.add(mod);
            });
            HashSet<String> alreadyExistsName = new HashSet<>();
            if (duplicateMods.size() > 1) {
                for (Mods mod : duplicateMods) { // CHECKING MODS FOR DUPLICATES
                    try {
                        ArrayList<String> reading = XmlFile.getXml(mod).read();
                        for (int i = 0; i < reading.size(); i++) {
                            try {
                                if (reading.get(i).contains(id)) {
                                    alreadyExistsName.add(reading.get(i + 1));
                                }
                            } catch (IndexOutOfBoundsException ignored) {
                            }
                        }
                    } catch (IncorrectFile ignored) {
                    }
                }
                if (alreadyExistsName.size() >= 2) {
                    Logs.out(LogsTypes.SPR_DB_CONFLICT, "Conflict ID " + id + " in " + duplicateMods);
                    Logs.out(LogsTypes.SPR_DB_CONFLICT, "Duplicate names = " + alreadyExistsName);
                }
            }

        } // FIND DUPLICATES MODS
        Logs.out(LogsTypes.INFO_CHECKER, "-------------------------CHECK END SPR_DB-------------------------");
    }

    private static void checkConflict(HashSet<String> IDs, String from, String id) {
        if (!IDs.contains(id)) {
            IDs.add(id);
        } else {
//            Logs.out(LogsTypes.SPRDB_WARNING, "Conflict ID in " + from + ", " + id);
        }
    }

    public static HashSet<String> checkConflictSongs(Songs song) throws IOException, JAXBException, IncorrectFile {
        return checkConflictMod(song.getMod());
    }

    public static HashSet<String> checkConflictMod(Mods mod) throws IOException, JAXBException, IncorrectFile {

        XmlFile xmlFile = new BinFile(XmlFile.getXml(mod)).convertBinToXml();
        Logs.out(LogsTypes.INFO_CHECKER, "Mod \"" + mod + "\" checking for spr_db conflicts...");
        HashSet<String> IDsForMod = new HashSet<>();
        SprDbGetterWriter sprDb = new SprDbGetterWriter(xmlFile);
        SpriteDatabase spriteDatabase = sprDb.unmarshaller();
        if (spriteDatabase.getSpriteSets().size() > 1) { // CHECKER SPRITESETS
            Logs.out(LogsTypes.WARNING, "SpriteSets error, 2 count. " + xmlFile);
        }
        spriteDatabase.getSpriteSets().get(0).getSpriteSetInfoList().forEach(spriteSetInfo -> {
            checkConflict(IDsForMod, sprDb.getXmlFile().getFullPath(), spriteSetInfo.getID());
            spriteSetInfo.getSprite().getSpritesInfoList().forEach(spriteInfo -> {
                checkConflict(IDsForMod, sprDb.getXmlFile().getFullPath(), spriteInfo.getID());
            });
            spriteSetInfo.getTexture().getSpriteTextureInfoList().forEach(textureInfo -> {
                checkConflict(IDsForMod, sprDb.getXmlFile().getFullPath(), textureInfo.getID());
            });
        });
        Logs.out(LogsTypes.INFO_CHECKER, "Mod \"" + mod + "\" OK");
        return IDsForMod;
    }

}