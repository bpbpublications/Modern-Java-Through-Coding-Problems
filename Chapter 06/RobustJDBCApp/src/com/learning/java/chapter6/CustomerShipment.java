/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Robust JDBC Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter6;

public class CustomerShipment {
    private int shipmentId;
    private String customerName;
    private String destination;
    private String status;

    public CustomerShipment(int shipmentId, String customerName, String destination, String status) {
        this.shipmentId = shipmentId;
        this.customerName = customerName;
        this.destination = destination;
        this.status = status;
    }

    public CustomerShipment(String customerName, String destination, String status) {
        this(0, customerName, destination, status);
    }

    public int getShipmentId() {
        return shipmentId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDestination() {
        return destination;
    }

    public String getStatus() {
        return status;
    }

    public void setShipmentId(int shipmentId) {
        this.shipmentId = shipmentId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return shipmentId + " | " + customerName + " | " + destination + " | " + status;
    }
}
