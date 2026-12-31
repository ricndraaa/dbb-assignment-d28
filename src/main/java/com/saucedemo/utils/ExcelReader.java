package com.saucedemo.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ExcelReader {

    private static final Logger log = LogManager.getLogger(ExcelReader.class);

    private ExcelReader() {
    }

    public static List<Map<String, String>> read(String resourcePath) {
        log.info("Membaca file Excel: {}", resourcePath);
        try (InputStream input = ExcelReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalArgumentException("File tidak ditemukan di resources: " + resourcePath);
            }
            try (Workbook workbook = WorkbookFactory.create(input)) {
                return readSheet(workbook.getSheetAt(0));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca file Excel: " + resourcePath, e);
        }
    }

    private static List<Map<String, String>> readSheet(Sheet sheet) {
        DataFormatter formatter = new DataFormatter();
        Row header = sheet.getRow(0);
        List<Map<String, String>> rows = new ArrayList<>();

        for (int r = 1; r <= sheet.getLastRowNum(); r++) {
            Row row = sheet.getRow(r);
            if (row == null || formatter.formatCellValue(row.getCell(0)).isBlank()) {
                continue;
            }
            Map<String, String> data = new LinkedHashMap<>();
            for (int c = 0; c < header.getLastCellNum(); c++) {
                data.put(formatter.formatCellValue(header.getCell(c)).trim(),
                        formatter.formatCellValue(row.getCell(c)).trim());
            }
            rows.add(data);
        }
        log.info("Jumlah baris data dari sheet '{}': {}", sheet.getSheetName(), rows.size());
        return rows;
    }
}
