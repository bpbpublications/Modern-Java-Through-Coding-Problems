package com.learning.java.chapter5.json;

public class PaymentResponse {
    private String transactionId;
    private double amount;
    private String currency;
    private String status;

    //Required no-arg constructor
    public PaymentResponse() {
    }
    
    public PaymentResponse(String transactionId, double amount, String currency, String status) {
		super();
		this.transactionId = transactionId;
		this.amount = amount;
		this.currency = currency;
		this.status = status;
	}

	// Getters and setters
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PaymentResponse {" + "\n" +
                "transactionId='" + transactionId + '\'' + "\n" +
                ", amount=" + amount + "\n" +
                ", currency='" + currency + '\'' + "\n" +
                ", status='" + status + '\'' +
                '}';
    }
}
