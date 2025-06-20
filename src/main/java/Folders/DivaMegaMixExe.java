package Folders;

import CustomExceptions.IncorrectFile;

public class DivaMegaMixExe extends BaseFile {
    public DivaMegaMixExe(String fullPath) throws IncorrectFile {
        super(fullPath);
        if (!isMegaMixFile(getFileName())) throw new IncorrectFile(fullPath + "isn't DivaMegaMix.exe");
    }

    public DivaMegaMixExe(BaseFile file) throws IncorrectFile {
        super(file.getFullPath());
        if (!isMegaMixFile(getFileName())) throw new IncorrectFile(file.getPath() + "isn't DivaMegaMix.exe");
    }

    public static boolean isMegaMixFile(String fileName) {
        return fileName.equalsIgnoreCase("DivaMegaMix.exe");
    }

}
