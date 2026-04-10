package Apps.AppExcel.Excel;

public class ExcelHelper {
    public String text;
    public CustomCellStyles cellType;

    public ExcelHelper(double text, CustomCellStyles cellType) {
        this(text + "", cellType);
    }

    public ExcelHelper(String text, CustomCellStyles cellType) {
        this.text = text;
        this.cellType = cellType;
    }

    public ExcelHelper(String text) {
        this.text = text;
    }

    public ExcelHelper() {
    }

    @Override
    public String toString() {
        return text;
    }
}
