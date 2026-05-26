package utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileOutputStream;
import java.util.List;

public class ExcelUtil {

    public static void writeData(String sheetName, List<String[]> data) {

        try {
            XSSFWorkbook wb = new XSSFWorkbook();
            XSSFSheet sheet = wb.createSheet(sheetName);

            int rowNum = 0;
            for (String[] rowData : data) {
                XSSFRow row = sheet.createRow(rowNum++);
                for (int i = 0; i < rowData.length; i++) {
                    row.createCell(i).setCellValue(rowData[i]);
                }
            }

            FileOutputStream fos = new FileOutputStream("src/test/resources/TestData.xlsx");
            wb.write(fos);
            wb.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

public static void writeRoomData(List<String[]> data) {
    writeData("Rooms_LowToHigh", data);
}

}