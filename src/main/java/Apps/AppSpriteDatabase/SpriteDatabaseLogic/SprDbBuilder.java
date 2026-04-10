package Apps.AppSpriteDatabase.SpriteDatabaseLogic;

import Apps.AppSpriteDatabase.SprDbApp.SprDbApp;
import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Folders.XmlFile;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import LogicAndObjects.Objects.Mods.ModsLogic.ModsType;
import LogicAndObjects.Objects.Songs.SongLogic.SongLogic;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects.SpriteDatabase;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.XMLObjects.SpriteInfo;
import Utility.Hashes.MurMurHashes2;
import GlobalResourses.App.CustomSongList;
import GlobalResourses.App.Globals;
import jakarta.xml.bind.JAXBException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class SprDbBuilder {
    private static HashMap<Long, String> murmurList;

    public static void rebuild(Collection<Mods> mods) {
        murmurList = new HashMap<>();
        int i = 0;
        for (Mods mod : mods) {
            i++;
            if (!(mod.containsType(ModsType.SONG) || mod.containsType(ModsType.MODULE))) continue;
            LogWorker.out(LogLevel.INFO, LogType.CHECKER, SprDbBuilder.class, "Mod \"" + mod + "\" getting...");
            try {
                XmlFile file = rebuildID(mod);
                file.toBin();
                SprDbApp.setProgress((double) i / mods.size());
            } catch (JAXBException | IncorrectFile e) {
                LogWorker.out(LogLevel.WARNING, LogType.SPRITE_DATABASE, SprDbBuilder.class, "Error to rebuild/convert xml/bin from " + mod, e);
            } catch (IOException ioe) {
                ioe.printStackTrace();
            }
        }
        murmurList = null;
    }

    private static XmlFile rebuildID(Mods mod) throws IOException, JAXBException, IncorrectFile {
        CustomSongList songListForMod = new CustomSongList(
                SongLogic.findSongs(Globals.SONG_LIST, mod)
                        .collect(Collectors.toCollection(ArrayList::new)));
        LogWorker.out(LogLevel.INFO, LogType.CHECKER, SprDbBuilder.class, "For \"" + mod + "\" rebuild spr_db...");
        XmlFile xmlFile = XmlFile.getXml(mod);
        SprDbGetterWriter sprDb = new SprDbGetterWriter(xmlFile);
        SpriteDatabase spriteDatabase = sprDb.unmarshaller();
        if (spriteDatabase.getSpriteSets().size() > 1) { // CHECKER SPRITESETS
            LogWorker.out(LogLevel.WARNING, LogType.SPRITE_DATABASE, SprDbBuilder.class, "SpriteSets error, 2 count.");
        }

        spriteDatabase.getSpriteSets().get(0).getSpriteSetInfoList().forEach(spriteSetInfo -> {
            AtomicInteger spriteIndex = new AtomicInteger();
            AtomicInteger textureIndex = new AtomicInteger();
            List<SpriteInfo> spritesInfoList = new ArrayList<>();
            spriteSetInfo.setID(getHash(spriteSetInfo.getName()) + "");

            spriteSetInfo.getSprite().getSpritesInfoList().forEach(spriteInfo -> {
                int songId = getSongID(spriteInfo.getName());
                if (songId == 0 || songListForMod.getByIdFirst(songId) != null) {
                    spriteInfo.setID(getHash(spriteInfo.getName()) + "");
                    spriteInfo.setIndex(spriteIndex.getAndIncrement() + "");
                    spritesInfoList.add(spriteInfo);
                }
            });
            spriteSetInfo.getTexture().getSpriteTextureInfoList().forEach(textureInfo -> {
                textureInfo.setID(getHash(textureInfo.getName()) + "");
                textureInfo.setIndex(textureIndex.getAndIncrement() + "");
            });

            spriteSetInfo.getSprite().setSpritesInfoList(spritesInfoList);
        });

        if (sprDb.writer(spriteDatabase)) {
            LogWorker.out(LogLevel.INFO, LogType.CHECKER, SprDbBuilder.class, "Mod \"" + mod + "\" complete");
        } else {
            LogWorker.out(LogLevel.INFO, LogType.CHECKER, SprDbBuilder.class, "Mod \"" + mod + "\" ERROR");
        }
        return xmlFile;
    }

    private static String getSongIdString(String str) {
        str = str.toUpperCase();
        if (str.startsWith("SPR_SEL_PVTMB_")) {
            str = str.replace("SPR_SEL_PVTMB_", "");
            return str.split("_")[0];
        }
        String[] list = str.split("_");
        for (String s : list) {
            if (s.startsWith("PV")) {
                return s.substring(2);
            }
            if (s.startsWith("THMB")) {
                return s.substring(4);
            }
            if (s.startsWith("MD")) {
                return str;
            }
        }
        return null;
    }

    private static int getSongID(String str) {
        return 0; // TURN OFF
//        String newStr = getSongIdString(str);
//        if (newStr != null && newStr.equals(str)) return 0;
//        return newStr == null ? -1 : MyUtilities.isInteger(newStr);
    }

    private static long getHash(String str) {
        long murmurHash = MurMurHashes2.calculate(str);
        while ((!murmurList.isEmpty()) && murmurList.containsKey(murmurHash) & canDuplicate(str)) {
            murmurHash--;
        }
        murmurList.put(murmurHash, str);
        return murmurHash;
    }

    private static boolean canDuplicate(String str) {
        if (str.startsWith("SPR_CMNITM_THMB"))
            return true;
        if (str.startsWith("SPR_SEL_PVTMB"))
            return true;
//        if (str.startsWith("SPR_SEL_PV"))
//            return false;
//        if (str.startsWith("SPRTEX_SEL_PV"))
//            return false;
//        if (str.equals("SPR_SEL_PVTMB"))
//            return false;
//        if (str.startsWith("SPRTEX_SEL_PVTMB"))
//            return false;
        return false;

    }
}
