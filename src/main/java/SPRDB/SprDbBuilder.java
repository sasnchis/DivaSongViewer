package SPRDB;

import Graphics.Apps.SprDbApp.SprDbApp;
import CustomExceptions.IncorrectFile;
import CustomExceptions.LogsTypes;
import Folders.XmlFile;
import Objects.Mods.Mods;
import Objects.Mods.ModsLogic.ModsType;
import Objects.Songs.SongLogic.SongLogic;
import SPRDB.XMLObjects.SpriteDatabase;
import SPRDB.XMLObjects.SpriteInfo;
import Utility.Hashes.MurMurHashes2;
import Utility.Logs;
import Resourses.App.CustomSongList;
import Resourses.App.Globals;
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
            Logs.out(LogsTypes.INFO_CHECKER, "Mod \"" + mod + "\" getting...");
            try {
                XmlFile file = rebuildID(mod);
                file.toBin();
                SprDbApp.setProgress((double) i / mods.size());
            } catch (JAXBException | IncorrectFile e) {
                Logs.out(LogsTypes.SPR_DB_WARNING, "Error to rebuild/convert xml/bin from " + mod + ", error: " + e);
//                e.printStackTrace();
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
        Logs.out(LogsTypes.INFO_CHECKER, "For \"" + mod + "\" rebuild spr_db...");
        XmlFile xmlFile = XmlFile.getXml(mod);
        SprDbGetterWriter sprDb = new SprDbGetterWriter(xmlFile);
        SpriteDatabase spriteDatabase = sprDb.unmarshaller();
        if (spriteDatabase.getSpriteSets().size() > 1) { // CHECKER SPRITESETS
            Logs.out(LogsTypes.WARNING, "SpriteSets error, 2 count. " + xmlFile);
        }

        spriteDatabase.getSpriteSets().get(0).getSpriteSetInfoList().forEach(spriteSetInfo -> {
            AtomicInteger spriteIndex = new AtomicInteger();
            AtomicInteger textureIndex = new AtomicInteger();
            List<SpriteInfo> spritesInfoList = new ArrayList<>();
            spriteSetInfo.setID(getHash(spriteSetInfo.getName()) + "");

            spriteSetInfo.getSprite().getSpritesInfoList().forEach(spriteInfo -> {
                int songId = getSongID(spriteInfo.getName());
                if (songId == 0 || songListForMod.getById(songId) != null) {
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
            Logs.out(LogsTypes.INFO_CHECKER, "Mod \"" + mod + "\" complete");
        } else {
            Logs.out(LogsTypes.INFO_CHECKER, "Mod \"" + mod + "\" ERROR");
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
