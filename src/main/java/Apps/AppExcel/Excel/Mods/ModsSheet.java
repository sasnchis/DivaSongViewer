package Apps.AppExcel.Excel.Mods;

import Apps.AppExcel.Excel.CustomCellStyles;
import Apps.AppExcel.Excel.ExcelHelper;
import Apps.AppExcel.Excel.SheetBase;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import LogicAndObjects.Objects.Mods.Mods;
import org.apache.poi.common.usermodel.HyperlinkType;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFHyperlink;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.util.ArrayList;
import java.util.List;

public class ModsSheet extends SheetBase {

    public ModsSheet(HSSFWorkbook file) {
        super(file);
    }

    @Override
    protected void createSheet() {
        super.createNewSheet("Mods");
    }

    public void fill(List<Mods> modsList, List<ModsExcel> toExcel) {
        setHeader(toExcel);
        int i = 2;
        for (Mods mod : modsList) {
            ArrayList<ExcelHelper> rowExcel = new ArrayList<>();
            for (ModsExcel modsExcel : toExcel) {
                rowExcel.add(modsExcel.get(mod));
            }
            HSSFRow row = insertRow(rowExcel, i);

            for (int j = 0; j < toExcel.size(); j++) {
                row.getCell(j).setCellStyle(getStyle(rowExcel.get(j).cellType));

                if (toExcel.get(j).get(mod).cellType == CustomCellStyles.FOLDERLINK) {
                    HSSFHyperlink link = book.getCreationHelper().createHyperlink(HyperlinkType.FILE);
                    String linkStr = mod.getTargetDir() + "\\" + rowExcel.get(j);
                    link.setAddress(encodeLink(linkStr));
                    HSSFCell cell = row.getCell(j);
                    cell.setHyperlink(link);
                } else if (toExcel.get(j).get(mod).cellType == CustomCellStyles.HYPERLINK) {
                    try {
                        HSSFHyperlink link = book.getCreationHelper().createHyperlink(HyperlinkType.URL);
                        link.setAddress(mod.getJson().getHomepage());
                        HSSFCell cell = currentSheet.getRow(i).getCell(j);
                        cell.setHyperlink(link);
                    } catch (NullPointerException e) {
                        LogWorker.out(LogLevel.INFO, LogType.MODS, getClass(), "Link for " + mod.toString() + " not found.");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            i++;
        }
    }
}
