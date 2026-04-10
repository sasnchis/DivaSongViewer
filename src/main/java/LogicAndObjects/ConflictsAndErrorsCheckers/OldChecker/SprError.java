package LogicAndObjects.ConflictsAndErrorsCheckers.OldChecker;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Folders.BinFile;
import LogicAndObjects.Folders.XmlFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsType;
import LogicAndObjects.Objects.Songs.Songs;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.SprDbGetterWriter;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects.SpriteDatabase;
import jakarta.xml.bind.JAXBException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

public class SprError { // TODO in file may be and showing file with errors and notification
    public static void startCheck(Collection<Mods> mods) {
        HashMap<HashSet<String>, Mods> errorCheck = new HashMap<>();
        for (Mods mod : mods) {
            if (!(mod.containsType(ModsType.SONG) || mod.containsType(ModsType.MODULE))) continue;
            LogWorker.out(LogLevel.INFO, LogType.CHECKER, SprError.class, "Mod \"" + mod + "\" getting...");
            try {
                HashSet<String> toAdd = checkConflictMod(mod);
                errorCheck.put(toAdd, mod);
            } catch (JAXBException | IncorrectFile | IOException e) {
                LogWorker.out(LogLevel.WARNING, LogType.CHECKER, SprError.class, "Error to read xml/bin from " + mod, e);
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
                    LogWorker.out(LogLevel.WARNING, LogType.SPRITE_DATABASE, SprError.class, "Conflict ID " + id + " in " + duplicateMods);
                    LogWorker.out(LogLevel.WARNING, LogType.SPRITE_DATABASE, SprError.class, "Duplicate names = " + alreadyExistsName);
                }
            }

        } // FIND DUPLICATES MODS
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
        LogWorker.out(LogLevel.INFO, LogType.CHECKER, SprError.class, "Mod \"" + mod + "\" checking for spr_db conflicts...");
        HashSet<String> IDsForMod = new HashSet<>();
        SprDbGetterWriter sprDb = new SprDbGetterWriter(xmlFile);
        SpriteDatabase spriteDatabase = sprDb.unmarshaller();
        if (spriteDatabase.getSpriteSets().size() > 1) { // CHECKER SPRITESETS
            LogWorker.out(LogLevel.WARNING, LogType.SPRITE_DATABASE, SprError.class, "SpriteSets error, 2 count. " + xmlFile);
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
        LogWorker.out(LogLevel.INFO, LogType.CHECKER, SprError.class, "Mod \"" + mod + "\" OK");
        return IDsForMod;
    }

}