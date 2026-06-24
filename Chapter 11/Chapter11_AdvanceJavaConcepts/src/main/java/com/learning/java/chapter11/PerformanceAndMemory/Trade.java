package com.learning.java.chapter11.PerformanceAndMemory;
/**
 * Chapter 11: Advanced Java Concepts - Performance and Memory
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 *  How to Run with Different GCs
 *  # G1 GC (default)
 *  java -XX:+UseG1GC -Xlog:gc* -Xmx256m -jar TradeSimulator.jar
 *  
 *  # ZGC
 *  java -XX:+UseZGC -Xlog:gc* -Xmx256m -jar TradeSimulator.jar
 *  
 *  # Shenandoah GC
 *  java -XX:+UseShenandoahGC -Xlog:gc* -Xmx256m -jar TradeSimulator.jar
 */
public class Trade {
    private final String symbol;
    private final double price;
    private final int quantity;

    public Trade(String symbol, double price, int quantity) {
        this.symbol = symbol;
        this.price = price;
        this.quantity = quantity;
    }

    public String getSymbol() {
		return symbol;
	}

	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	@Override
    public String toString() {
        return String.format("Trade[symbol=%s, price=%.2f, qty=%d]", symbol, price, quantity);
    }
}
