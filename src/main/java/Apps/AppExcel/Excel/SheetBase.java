package Apps.AppExcel.Excel;


import GlobalResourses.App.Globals;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

abstract public class SheetBase {
    protected final HSSFWorkbook book;
    protected HSSFSheet currentSheet;

    public SheetBase(HSSFWorkbook file) {
        this.book = file;
        createSheet();
        setFrom();
    }

    public HSSFWorkbook getBook() {
        return book;
    }

    protected void setFrom() {
        Row row = currentSheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellValue("Created by SongViewer " + Globals.VERSION);

        CellStyle style = book.createCellStyle();
        Font font = book.createFont();
        font.setFontName("Times New Roman");
        font.setFontHeight((short) 160);
        style.setFont(font);

        cell.setCellStyle(style);
    }

    public HSSFRow insertRow(List<?> list, int rowNumber) {
        if (rowNumber <= 0) throw new RuntimeException("Incorrect RowNumber in Apps.AppExcel.Excel");
        HSSFRow row = currentSheet.createRow(rowNumber);
        for (int i = 0; i < list.size(); i++) {
            Cell cell = row.createCell(i);
            cell.setCellValue(list.get(i).toString());
        }
        return row;
    }

    public void setHeader(List<?> list) {
        // TODO use toString to set header
//        XSSFSheet sheet = file.sheet
        insertRow(list, 1);
    }

    abstract protected void createSheet();

    protected void createNewSheet(String name) {
        currentSheet = book.createSheet(name);
    }

    public HSSFSheet selectSheet(String name) {
        currentSheet = book.getSheet(name);
        return book.getSheet(name);
    }

    public HSSFSheet selectSheet(int orderNumber) {
        currentSheet = book.getSheetAt(orderNumber);
        return book.getSheetAt(orderNumber);
    }

    protected CellStyle getStyle(CustomCellStyles style) {
        CellStyle output = book.createCellStyle();
        Font font = book.createFont();
        font.setFontName("Times New Roman");
        font.setFontHeight((short) 240);
        output.setFont(font);
        DataFormat format = book.createDataFormat();
        switch (style) {
            case STRING:
                return output;
            case NUMERIC:
                output.setDataFormat(format.getFormat("# ##"));
                return output;
            case NUMERIC_DOT_1:
                output.setDataFormat(format.getFormat("0.0"));
                return output;
            case DATE:
                output.setDataFormat(format.getFormat("DD.MM.YYYY"));
                return output;
            case HYPERLINK:
            case FOLDERLINK:
                font.setUnderline(Font.U_SINGLE);
                font.setColor(IndexedColors.BLUE.index);
                output.setFont(font);
                return output;
        }
        return output;

    }

    protected static String encodeLink(String path) {
        path = path.replace("/", "\\");
        return URLEncoder.encode(path, StandardCharsets.UTF_8)
                .replace("+", "%20");
    }
}
