package com.learning.java.chapter5.model;

public class SettlementSummary {
    private String 	source;
    private int 	totalTransactions;
    private double 	totalAmount;

    public SettlementSummary(String source, int totalTransactions, double totalAmount) {
        this.source = source;
        this.totalTransactions = totalTransactions;
        this.totalAmount = totalAmount;
    }

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public int getTotalTransactions() {
		return totalTransactions;
	}

	public void setTotalTransactions(int totalTransactions) {
		this.totalTransactions = totalTransactions;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	@Override
	public String toString() {
		return "SettlementSummary [source=" + source + ", totalTransactions=" + totalTransactions + ", totalAmount="
				+ totalAmount + "]";
	}

}
