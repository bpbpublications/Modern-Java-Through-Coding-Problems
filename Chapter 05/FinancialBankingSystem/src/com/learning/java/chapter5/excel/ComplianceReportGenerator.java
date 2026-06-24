package com.learning.java.chapter5.excel;


import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.learning.java.chapter5.model.SettlementSummary;

public class ComplianceReportGenerator 
{

	public void generateStyledExcelReport(String filePath, List<SettlementSummary> entries) throws IOException 
	{
     Workbook workbook = new XSSFWorkbook();
     org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("Audit Report");

     // Header Style
     CellStyle headerStyle = workbook.createCellStyle();
     Font font = workbook.createFont();
     font.setBold(true);
     headerStyle.setFont(font);

     // Header Row
     Row header = sheet.createRow(0);
     String[] headers = {"Source", "Total Amount", "Total Transactions"};
     for (int i = 0; i < headers.length; i++) {
         Cell cell = header.createCell(i);
         cell.setCellValue(headers[i]);
         cell.setCellStyle(headerStyle);
     }

     // Data Rows
     int rowIndex = 1;
     for (SettlementSummary entry : entries) 
     {
         Row row = sheet.createRow(rowIndex++);
         row.createCell(0).setCellValue(entry.getSource());
         row.createCell(1).setCellValue(entry.getTotalAmount());
         row.createCell(2).setCellValue(entry.getTotalTransactions());
     }

     for (int i = 0; i < headers.length; i++) {
         sheet.autoSizeColumn(i);
     }

     try (FileOutputStream out = new FileOutputStream(filePath)) {
         workbook.write(out);
     }
     workbook.close();
     System.out.println("**** Compliance Report Generated (Excel) ****");
     System.out.println("Total entries found : "+entries.size());
 }
}
