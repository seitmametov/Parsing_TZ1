package com.example.test3;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

public class ExcelWriter {

    public static void write(List<Company> list, String path) throws Exception {

        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Fedresurs");

        String[] headers = {
                "ИНН", "Название", "ОГРН", "Адрес", "Регион",
                "Категория", "Статус", "№ дела",
                "Арбитражный", "Стадия", "Дата стадии"
        };

        Row h = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            h.createCell(i).setCellValue(headers[i]);
        }

        int r = 1;
        for (Company c : list) {
            Row row = sheet.createRow(r++);
            row.createCell(0).setCellValue(c.inn);
            row.createCell(1).setCellValue(c.name);
            row.createCell(2).setCellValue(c.ogrn);
            row.createCell(3).setCellValue(c.address);
            row.createCell(4).setCellValue(c.region);
            row.createCell(5).setCellValue(c.category);
            row.createCell(6).setCellValue(c.status);
            row.createCell(7).setCellValue(c.caseNumber);
            row.createCell(8).setCellValue(c.arbitrManeger);
            row.createCell(9).setCellValue(c.legalStatus);
            row.createCell(10).setCellValue(c.legalStatusDate);
        }

        try (FileOutputStream fos = new FileOutputStream(path)) {
            wb.write(fos);
        }
        wb.close();
    }
}
