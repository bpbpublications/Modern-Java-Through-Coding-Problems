/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - NoSQL Database
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Redis Rate Limiter Client
 */
package main.java.com.learning.java.chapter6;

public class RateLimiterClient 
{
    public static void main(String[] args) throws InterruptedException 
    {
        for (int i = 1; i <= 10; i++)
        {
            boolean allowed = RedisRateLimiterServer.isAllowed();
            if (allowed) 
            {
                System.out.println("Request " + i + " ✅ Allowed");
            } 
            else 
            {
                System.out.println("Request " + i + " ❌ Rate limit exceeded");
            }
            Thread.sleep(1000); // 1-second interval
        }
    }
    
}
