package Utilities;


import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class ExcelUtils {
    public static Object[][] readExcel(String path, String sheetName) {
        List<Object[]> rows = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
            XSSFSheet sheet = workbook.getSheet(sheetName);
            DataFormatter formatter = new DataFormatter();
            Iterator<org.apache.poi.ss.usermodel.Row> iterator = sheet.iterator();
            boolean header = true;
            while (iterator.hasNext()) {
                org.apache.poi.ss.usermodel.Row current = iterator.next();
                if (header) {
                    header = false;
                    continue;
                }
                String Location = formatter.formatCellValue(current.getCell(0));
                String checkInDate = formatter.formatCellValue(current.getCell(1));
                String checkOutDate = formatter.formatCellValue(current.getCell(2));
                String HotelName = formatter.formatCellValue(current.getCell(3));
                rows.add(new Object[]{Location, checkInDate, checkOutDate, HotelName});
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        Object[][] arr = new Object[rows.size()][];
        return rows.toArray(arr);
    }
}