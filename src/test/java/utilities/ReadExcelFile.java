package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelFile {

    public static String getCellValue(String fileName, String sheetName, int rowNo, int cellNo) {
        try (FileInputStream inputStream = new FileInputStream(fileName);
             XSSFWorkbook workBook = new XSSFWorkbook(inputStream)) {

            XSSFSheet excelSheet = workBook.getSheet(sheetName);
            if (excelSheet.getRow(rowNo) == null || excelSheet.getRow(rowNo).getCell(cellNo) == null) {
                return "";
            }
            // DataFormatter number ko bhi text bana ke deta hai, getStringCellValue waha fail ho jata tha
            return new DataFormatter().formatCellValue(excelSheet.getRow(rowNo).getCell(cellNo));

        } catch (Exception e) {
            System.out.println("Excel padhne me gadbad: " + e.getMessage());
            return "";
        }
    }

    public static int getRowCount(String fileName, String sheetName) {
        try (FileInputStream inputStream = new FileInputStream(fileName);
             XSSFWorkbook workBook = new XSSFWorkbook(inputStream)) {

            return workBook.getSheet(sheetName).getLastRowNum() + 1;

        } catch (Exception e) {
            System.out.println("Excel padhne me gadbad: " + e.getMessage());
            return 0;
        }
    }

    public static int getColCount(String fileName, String sheetName) {
        try (FileInputStream inputStream = new FileInputStream(fileName);
             XSSFWorkbook workBook = new XSSFWorkbook(inputStream)) {

            return workBook.getSheet(sheetName).getRow(0).getLastCellNum();

        } catch (Exception e) {
            System.out.println("Excel padhne me gadbad: " + e.getMessage());
            return 0;
        }
    }
}