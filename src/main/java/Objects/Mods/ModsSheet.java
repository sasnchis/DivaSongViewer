package Objects.Mods;

import Excel.CustomCellStyles;
import Excel.ExcelHelper;
import Excel.SheetBase;
import CustomExceptions.LogsTypes;
import Utility.Logs;
import org.apache.poi.common.usermodel.HyperlinkType;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.ArrayList;
import java.util.List;

public class ModsSheet extends SheetBase {

    public ModsSheet(XSSFWorkbook file) {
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
            Row row = insertRow(rowExcel, i);

            for (int j = 0; j < toExcel.size(); j++) {
                row.getCell(j).setCellStyle(getStyle(rowExcel.get(j).cellType));

                if (toExcel.get(j).get(mod).cellType == CustomCellStyles.FOLDERLINK) {
                    Hyperlink link = book.getCreationHelper().createHyperlink(HyperlinkType.FILE);
                    String linkStr = mod.getTargetDir() + "\\" + rowExcel.get(j);
                    link.setAddress(encodeLink(linkStr));
                    Cell cell = row.getCell(j);
                    cell.setHyperlink(link);
                } else if (toExcel.get(j).get(mod).cellType == CustomCellStyles.HYPERLINK) {
                    try {
                        Hyperlink link = book.getCreationHelper().createHyperlink(HyperlinkType.URL);
                        link.setAddress(mod.getJson().getHomepage());
                        Cell cell = currentSheet.getRow(i).getCell(j);
                        cell.setHyperlink(link);
                    } catch (NullPointerException e) {
                        Logs.out(LogsTypes.INFO, "Link for " + mod.toString() + " not found.");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            i++;
        }
    }
}
