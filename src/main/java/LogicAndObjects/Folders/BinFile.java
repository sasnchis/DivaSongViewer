package LogicAndObjects.Folders;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Objects.Mods.Mods;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.SprDbBinToXml;

import java.io.File;

public class BinFile extends BaseFile {

    public BinFile(String fullPath) throws IncorrectFile {
        super(fullPath);
        if (!isBin(getFileName()) && exists()) throw new IncorrectFile("Incorrect file");
    }

    public BinFile(File file) throws IncorrectFile {
        super(file);
        if (!isBin(getFullPath()) && exists()) throw new IncorrectFile("Incorrect file");
    }

    public BinFile(XmlFile xmlFile) throws IncorrectFile {
        super(xmlFile.getFullPath().replace(".xml", ".bin"));
        if (!isBin(getFullPath()) && exists()) throw new IncorrectFile("Incorrect file");
    }

    public static BinFile getBin(Mods mod) throws IncorrectFile { // GET MOD_SPR_DB.XML file from mod folder
        File getPath = new File(mod.getTargetDir() + "\\rom");
        return new BinFile(getPath + "\\2d\\mod_spr_db.bin");
    }

    public static boolean isBin(String path) {
        return isExtension(path, ".bin");
    }

    public XmlFile convertBinToXml() throws IncorrectFile {
        if (!exists()) return null;
        SprDbBinToXml.DataBaseConvertor(getFullPath());
        return new XmlFile(getFullPath().replace(".bin", ".xml"));
    }

    @Override
    public String toString() {
        return "BinFile{" + getFullPath() + "}";
    }
}
