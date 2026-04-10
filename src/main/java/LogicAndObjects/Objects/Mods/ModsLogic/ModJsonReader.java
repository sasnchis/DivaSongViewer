package LogicAndObjects.Objects.Mods.ModsLogic;

import Utility.ReadersAndWriters.TxtReader;
import com.google.gson.Gson;

import java.io.File;

public class ModJsonReader {
    private final ModJson modJsonInfo;
    public ModJsonReader(String targetPath) {
        TxtReader txtReader = new TxtReader(targetPath, "mod.json") {
            @Override
            public String notEmpty(String s) {
                return s;
            }
        };
        modJsonInfo = new Gson().fromJson(txtReader.readerAsString(), ModJson.class);
    }
    public String getID() {
        return modJsonInfo.id;
    }
    public String getPreview() {
        return modJsonInfo.preview;
    }
    public String getSubmitter() {
        return modJsonInfo.submitter;
    }
    public String getAvi() {
        return modJsonInfo.avi;
    }
    public String getUpic() {
        return modJsonInfo.upic;
    }
    public String getCaticon() {
        return modJsonInfo.caticon;
    }
    public String getCat() {
        return modJsonInfo.cat;
    }
    public String getDescription() {
        return modJsonInfo.description;
    }
    public String getHomepage() {
        return modJsonInfo.homepage;
    }
    public String getLastUpdate() {
        return modJsonInfo.lastupdate;
    }

    public static boolean jsonExists(String targetDir) {
        File file = new File(targetDir + "\\mod.json");
        return file.exists();
    }
}
