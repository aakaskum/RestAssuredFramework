package api.Utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class XLUtility {
	
	String path;
	
	
	public XLUtility(String path) {
		
		this.path=path;
	}
	
	
	   // ✅ Get row count
    public int getRowCount(String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);
        int rowCount = sheet.getLastRowNum();  // returns last row index
        wb.close();
        fis.close();
        return rowCount;
    }

    // ✅ Get cell count
    public int getCellCount(String sheetName, int rowNum) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        int cellCount = row.getLastCellNum();  // returns number of cells in row
        wb.close();
        fis.close();
        return cellCount;
    }

    // ✅ Get cell data
    public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);

        DataFormatter formatter = new DataFormatter();
        String data = formatter.formatCellValue(cell);

        wb.close();
        fis.close();
        return data;
    }
	

    /**
     * Load workbook from file path
     */
    private static Workbook getWorkbook(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        if (filePath.endsWith(".xlsx")) {
            return new XSSFWorkbook(fis);
        } else if (filePath.endsWith(".xls")) {
            return new HSSFWorkbook(fis);
        } else {
            throw new IllegalArgumentException("Invalid file format. Only .xls or .xlsx supported.");
        }
    }

    /**
     * Read a single cell value
     */
    public static String readCell(String filePath, String sheetName, int rowIndex, int colIndex) throws IOException {
        Workbook workbook = getWorkbook(filePath);
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowIndex);
        Cell cell = row.getCell(colIndex);
        DataFormatter formatter = new DataFormatter();
        String value = formatter.formatCellValue(cell);
        workbook.close();
        return value;
    }

    /**
     * Read entire row as list of strings
     */
    public static List<String> readRow(String filePath, String sheetName, int rowIndex) throws IOException {
        Workbook workbook = getWorkbook(filePath);
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowIndex);
        List<String> rowData = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();
        for (Cell cell : row) {
            rowData.add(formatter.formatCellValue(cell));
        }
        workbook.close();
        return rowData;
    }

    /**
     * Read entire column as list of strings
     */
    public static List<String> readColumn(String filePath, String sheetName, int colIndex) throws IOException {
        Workbook workbook = getWorkbook(filePath);
        Sheet sheet = workbook.getSheet(sheetName);
        List<String> colData = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();
        for (Row row : sheet) {
            Cell cell = row.getCell(colIndex);
            if (cell != null) {
                colData.add(formatter.formatCellValue(cell));
            }
        }
        workbook.close();
        return colData;
    }

    /**
     * Read entire sheet as list of rows (each row is a list of strings)
     */
    public static List<List<String>> readSheet(String filePath, String sheetName) throws IOException {
        Workbook workbook = getWorkbook(filePath);
        Sheet sheet = workbook.getSheet(sheetName);
        List<List<String>> sheetData = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        for (Row row : sheet) {
            List<String> rowData = new ArrayList<>();
            for (Cell cell : row) {
                rowData.add(formatter.formatCellValue(cell));
            }
            sheetData.add(rowData);
        }
        workbook.close();
        return sheetData;
    }
}
