/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - SQLite Database
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Fuel Logistic Dashboard
 */
package com.learning.java.chapter6;

import java.sql.SQLException;

public class FuelLogisticDashboard 
{
    public static void main(String[] args) 
    {
        try 
        {
            SQLiteLogisticsDB service = new SQLiteLogisticsDB();
            service.init();
            service.setupDatabase();
            service.insertSampleData();
            service.insertFuelLogs();
            service.displayFuelEfficiencyReport();
            service.displayDriverWiseDistance();
        } 
        catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }
}
