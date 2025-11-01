package com.company.framework.utils;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExcelUtils {
    private static Workbook workbook;
    private static Sheet sheet;

    public static void loadExcel(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(new File(filePath))) {
            if (filePath.endsWith(".xlsx")) {
                workbook = new XSSFWorkbook(fis);
            } else if (filePath.endsWith(".xls")) {
                workbook = new HSSFWorkbook(fis);
            } else {
                throw new IllegalArgumentException("Invalid Excel file format: " + filePath);
            }
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet not found: " + sheetName);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error loading Excel file: " + filePath, e);
        }


    }

    public static String getCellData(int rowNum, int colNum) {
        Cell cell = sheet.getRow(rowNum).getCell(colNum);
        return getCellValueAsString(cell);
    }

    public static Object[][] getAllData() {
        int totalRows = sheet.getPhysicalNumberOfRows();
        int totalCols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[totalRows - 1][totalCols]; // Exclude header row

        for (int i = 1; i < totalRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                data[i - 1][j] = getCellValueAsString(sheet.getRow(i).getCell(j));
            }
        }
        return data;
    }

    public static List<Map<String, String>> getDataAsList() {
        List<Map<String, String>> dataList = new ArrayList<>();

        Row headerRow = sheet.getRow(0);
        int totalRows = sheet.getPhysicalNumberOfRows();
        int totalCols = headerRow.getPhysicalNumberOfCells();

        for (int i = 1; i < totalRows; i++) {
            Map<String, String> rowMap = new LinkedHashMap<>();
            Row currentRow = sheet.getRow(i);

            for (int j = 0; j < totalCols; j++) {
                String header = getCellValueAsString(headerRow.getCell(j));
                String value = getCellValueAsString(currentRow.getCell(j));
                rowMap.put(header, value);
            }
            dataList.add(rowMap);
        }
        return dataList;
    }
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }

    /**
     * Closes the workbook to free resources.
     */
    public static void closeWorkbook() {
        try {
            if (workbook != null) {
                workbook.close();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error closing Excel workbook", e);
        }
    }
}
