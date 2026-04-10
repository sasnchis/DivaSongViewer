package LogicAndObjects.Folders;

import LogicAndObjects.CustomExceptions.IncorrectFile;
import LogicAndObjects.Objects.Mods.Mods;
import Apps.AppSpriteDatabase.SpriteDatabaseLogic.SprDbBinToXml;
import Utility.ReadersAndWriters.TxtReader;

import java.io.File;
import java.util.ArrayList;

public class XmlFile extends BaseFile {

    public XmlFile(String fullPath) throws IncorrectFile {
        super(fullPath);
        if (!isXml(getFullPath()) && exists()) throw new IncorrectFile("Not XML file " + getFullPath());
    }
    public XmlFile(BinFile binFile) throws IncorrectFile {
        super(binFile.getFullPath().replace(".bin", ".xml"));
        if (!isXml(getFullPath()) && exists()) throw new IncorrectFile("Not XML file " + getFullPath());
    }

    public ArrayList<String> read() {
        TxtReader reader = new TxtReader(getFile()) {
            @Override
            public String notEmpty(String s) {
                return s;
            }
        };
        return reader.read();
    }

    public String readerAsString() {
        StringBuilder output = new StringBuilder();
        read().forEach(str -> {
            output.append(str).append("\n");
        });
        return output.toString();
    }

    public String findLine(String str) {
        TxtReader reader = new TxtReader(getFile()) {
            @Override
            public String notEmpty(String s) {
                return s;
            }
        };
        return reader.findText(str);
    }

    public int findNumberLine(String str) {
        ArrayList<String> reading = read();
        if (reading == null) return -1;
        int i = 0;
        while (!reading.get(i++).contains(str)) {};
        return i;
    }

    public static boolean isXml(String path) {
        return isExtension(path, ".xml");
    }

    @Override
    public String toString() {
        return "XmlFile{" + getFullPath() + "}";
    }

    public static XmlFile getXml(Mods mod) throws IncorrectFile { // GET MOD_SPR_DB.XML file from mod folder
        File getPath = new File(mod.getTargetDir() + "\\rom");
        XmlFile xmlFile = new XmlFile(getPath + "\\2d\\mod_spr_db.xml");
//        if (!xmlFile.exists()) {
//            BinFile binFile = new BinFile(getPath + "\\2d\\mod_spr_db.bin");
//            if (!binFile.exists()) throw new IncorrectFile("Bin file not found " + binFile);
//            binFile.convertBinToXml();
//        }
        return xmlFile;
    }

    public BinFile toBin() throws IncorrectFile {
        SprDbBinToXml.DataBaseConvertor(getFullPath());
        return new BinFile(getFullPath().replace(".xml", ".bin"));
    }
}
