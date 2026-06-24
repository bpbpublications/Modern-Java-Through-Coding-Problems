/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - NoSQL Database
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Redis Rate Limiter Server
 */
package main.java.com.learning.java.chapter6;

import java.io.IOException;

import redis.clients.jedis.Jedis;
import redis.embedded.RedisServer;

public class RedisRateLimiterServer 
{
    private static final String KEY = "rate:client1";
    private static final int LIMIT = 5;
    private static final int WINDOW_SECONDS = 10;

    private static RedisServer redisServer;

    public static void main(String[] args) 
    {
        try 
        {
            redisServer = new RedisServer(6379);
            redisServer.start();
            System.out.println("**** Redis RateLimiter Server started at port 6379 ****");
            

            System.out.println("**********************************************************");
            System.out.println("-> Redis RateLimiter Server Started <-");
            System.out.println("→ Port              : 6379");
            System.out.println("→ Rate Limit        : " + LIMIT + " requests");
            System.out.println("→ Time Window       : " + WINDOW_SECONDS + " seconds");
            System.out.println("→ Jedis Connection  : localhost:6379");
            System.out.println("**********************************************************");


            // Keep server alive indefinitely
            Thread.sleep(Long.MAX_VALUE);

        } catch (IOException e) {
            System.err.println("Failed to start/stop Redis server: " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Server interrupted.");
        } finally {
            if (redisServer != null) 
            {
                try {
                    redisServer.stop();
                    System.out.println("Redis Server stopped.");
                } catch (IOException e) {
                    System.err.println("Failed to stop Redis server cleanly: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }

    public static boolean isAllowed() 
    {
        try (Jedis jedis = new Jedis("localhost", 6379)) {
            long count = jedis.incr(KEY);

            if (count == 1) {
                jedis.expire(KEY, WINDOW_SECONDS);
            }

            boolean allowed = count <= LIMIT;
            return allowed;
        }
    }
}
