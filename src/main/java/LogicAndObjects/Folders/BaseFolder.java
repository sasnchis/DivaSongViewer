package LogicAndObjects.Folders;

import java.io.File;
import java.net.URISyntaxException;

public class BaseFolder {
    private static final String TESTING = "\\target\\classes";
    static String path;

    public BaseFolder() {
        try {
            loadRuntimePath();
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public String getPath() {
        return path;
    }

    private static String getRunPath() throws URISyntaxException {
        return new File(BaseFolder.class.getProtectionDomain().getCodeSource().getLocation()
                .toURI()).getPath();
    }

    private static void loadRuntimePath() throws URISyntaxException {
        path = BaseFolder.getRunPath();
        if (path.contains(TESTING)) path = path.replace(TESTING, "");
        if (path.contains(".jar")) path = path.substring(0, path.lastIndexOf("\\"));
    }
}
