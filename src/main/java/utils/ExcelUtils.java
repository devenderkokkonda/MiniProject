package utils;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils {

    public static String getCellData(String path, int row, int col) {
        try {
            FileInputStream fis = new FileInputStream(path);
            XSSFWorkbook wb = new XSSFWorkbook(fis);
            XSSFSheet sheet = wb.getSheetAt(0);

            String data = sheet.getRow(row).getCell(col).getStringCellValue();
            wb.close();
            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}