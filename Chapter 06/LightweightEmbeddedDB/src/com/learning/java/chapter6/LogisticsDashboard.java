/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Logistics Dashboard
 */
package com.learning.java.chapter6;

import java.sql.SQLException;

public class LogisticsDashboard 
{
    public static void main(String[] args) 
    {
        try
        {
        	InMemoryLogisticsDB service = new InMemoryLogisticsDB();
        	service.init();				
            service.setupDatabase();
            service.insertSampleData();
            service.displayLongTrips(300);
            service.displayDriverWiseDistance();
        } 
        catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }
}
