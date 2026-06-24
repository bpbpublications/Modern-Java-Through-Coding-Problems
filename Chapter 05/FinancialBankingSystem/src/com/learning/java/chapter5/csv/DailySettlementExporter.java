package com.learning.java.chapter5.csv;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

import com.learning.java.chapter5.model.SettlementSummary;
import com.opencsv.CSVWriter;

public class DailySettlementExporter 
{
    public void writeToCSV(List<SettlementSummary> summaries, String filePath) throws Exception 
    {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) 
        {
            writer.writeNext(new String[]{"Source", "Total Transactions", "Total Amount"});
            for (SettlementSummary s : summaries) 
            {
                writer.writeNext(new String[]{
                        s.getSource(),
                        String.valueOf(s.getTotalTransactions()),
                        String.valueOf(s.getTotalAmount())
                });
            }
        }
        System.out.println("**** Daily Settlement Report Generated (CSV) ****");
        System.out.println("Total settlement done : "+summaries.size());
    }
    
    public List<SettlementSummary> createSampleSummaries() 
    {
        List<SettlementSummary> list = new ArrayList<>();
        
        list.add(new SettlementSummary("Paytm", 120, 45600.50));
        list.add(new SettlementSummary("Google Pay", 80, 32999.99));
        list.add(new SettlementSummary("PhonePe", 65, 21500.00));
        list.add(new SettlementSummary("UPI", 150, 78900.75));

        return list;
    }
}