/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Robust JDBC Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter6;

public class InventoryItem 
{
    private int    id;
    private String hubName;
    private String itemName;
    private int     quantity;

    public InventoryItem() {}

    public InventoryItem(int id, String hubName, String itemName, int quantity) {
        this.id = id;
        this.hubName = hubName;
        this.itemName = itemName;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getHubName() {
        return hubName;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setHubName(String hubName) {
        this.hubName = hubName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "InventoryItem{" +
               "id=" + id +
               ", hubName='" + hubName + '\'' +
               ", itemName='" + itemName + '\'' +
               ", quantity=" + quantity +
               '}';
    }
}
