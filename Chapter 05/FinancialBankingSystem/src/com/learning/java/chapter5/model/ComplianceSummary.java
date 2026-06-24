package com.learning.java.chapter5.model;

public class ComplianceSummary {
    private String 	month;
    private int 	totalTxns;
    private double 	totalValue;
    
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public int getTotalTxns() {
		return totalTxns;
	}
	public void setTotalTxns(int totalTxns) {
		this.totalTxns = totalTxns;
	}
	public double getTotalValue() {
		return totalValue;
	}
	public void setTotalValue(double totalValue) {
		this.totalValue = totalValue;
	}
	@Override
	public String toString() {
		return "ComplianceSummary [month=" + month + ", totalTxns=" + totalTxns + ", totalValue=" + totalValue + "]";
	}
  
}
