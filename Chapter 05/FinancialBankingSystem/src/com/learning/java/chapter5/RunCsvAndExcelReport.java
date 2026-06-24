package com.learning.java.chapter5;

import java.util.List;

import com.learning.java.chapter5.csv.DailySettlementExporter;
import com.learning.java.chapter5.excel.ComplianceReportGenerator;
import com.learning.java.chapter5.model.SettlementSummary;

public class RunCsvAndExcelReport {
	 public static void main(String[] args) throws Exception 
	 {
		 System.out.println("**** Start report generation process ****");
	     String csvReport = "DailySettlementReport.csv";
	     String excelReport = "ComplianceReport.xlsx";
	
	     DailySettlementExporter csvProcessor = new DailySettlementExporter();
	     List<SettlementSummary> entries = csvProcessor.createSampleSummaries();
	     csvProcessor.writeToCSV(entries, csvReport);
	
	     ComplianceReportGenerator excelGenerator = new ComplianceReportGenerator();
	     excelGenerator.generateStyledExcelReport(excelReport, entries);
	
	     System.out.println("**** CSV and Excel processing completed ****");
	 }
}
