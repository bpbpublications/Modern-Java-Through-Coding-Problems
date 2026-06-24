package com.learning.java.chapter5.xml;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.learning.java.chapter5.model.BankTransaction;

public class RegulatoryXmlReportProcessor 
{
	private Document document;

    public void loadDocument(String filePath) throws Exception {
        File file = new File(filePath);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        this.document = builder.parse(file);
        document.getDocumentElement().normalize();
    }

    public List<BankTransaction> getAllTransactions() {
        List<BankTransaction> transactions = new ArrayList<>();
        NodeList txnNodes = document.getElementsByTagName("transaction");

        for (int i = 0; i < txnNodes.getLength(); i++) {
            Element txnElement = (Element) txnNodes.item(i);

            String id = txnElement.getAttribute("id");
            String type = txnElement.getElementsByTagName("type").item(0).getTextContent();
            double amount = Double.parseDouble(txnElement.getElementsByTagName("amount").item(0).getTextContent());
            String status = txnElement.getElementsByTagName("status").item(0).getTextContent();

            BankTransaction txn = new BankTransaction(id, type, amount, status);
            transactions.add(txn);
        }
        return transactions;
    }
    
    public List<BankTransaction> getTransactionsByType(String type) {
        List<BankTransaction> filtered = new ArrayList<>();
        for (BankTransaction txn : getAllTransactions()) {
            if (txn.getType().equalsIgnoreCase(type)) {
                filtered.add(txn);
            }
        }
        return filtered;
    }
    
    public double calculateTotalAmountByType(String type) {
        double total = 0;
        for (BankTransaction txn : getTransactionsByType(type)) 
        {   if("Completed".equalsIgnoreCase(txn.getStatus()))
            	total += txn.getAmount();
        }
        return total;
    }

    public void printTransactionSummary(List<BankTransaction> transactions) {
        System.out.println("**** XML Bank Transaction Summary ****");
        for (BankTransaction txn : transactions) {
            System.out.println(txn);
        }
    }
}
