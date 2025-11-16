package Objects.Songs;

import Excel.CustomCellStyles;
import Excel.ExcelHelper;
import Excel.SheetBase;
import org.apache.poi.common.usermodel.HyperlinkType;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.ArrayList;
import java.util.List;

public class SongSheet extends SheetBase {

    public SongSheet(XSSFWorkbook file) {
        super(file);
    }

    @Override
    protected void createSheet() {
        super.createNewSheet("Songs");
    }

    public void fill(List<Songs> songList, List<SongExcel> toExcel) {
        setHeader(toExcel);
        int i = 2;
        for (Songs song : songList) {
            ArrayList<ExcelHelper> rowExcel = new ArrayList<>();
            for (SongExcel songExcel : toExcel) {
                rowExcel.add(songExcel.get(song));
            }
            Row row = insertRow(rowExcel, i);
            for (int j = 0; j < toExcel.size(); j++) {
                row.getCell(j).setCellStyle(getStyle(rowExcel.get(j).cellType));

                if (toExcel.get(j).get(song).cellType == CustomCellStyles.FOLDERLINK) {
                    Hyperlink link = book.getCreationHelper().createHyperlink(HyperlinkType.FILE);
                    String linkStr = song.getMod().getTargetDir() + "\\" + rowExcel.get(j);
                    link.setAddress(encodeLink(linkStr));
                    Cell cell = row.getCell(j);
                    cell.setHyperlink(link);
//                    currentSheet.addHyperlink();
                } else if (toExcel.get(j).get(song).cellType == CustomCellStyles.HYPERLINK) {
                    Hyperlink link = book.getCreationHelper().createHyperlink(HyperlinkType.URL);
//                    link.setAddress(song.getMod().getTargetDir()+"\\"+row.get(j));
                    Cell cell = currentSheet.getRow(i).getCell(j);
                    cell.setHyperlink(link);
                }
            }
            i++;
        }
//        setColumnStyles(toExcel.stream().map(SongExcel::getType).collect(Collectors.toCollection(ArrayList::new)));
    }
}
