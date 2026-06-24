/**
 * Chapter 3: Exception Handling Examples - Currency Converter
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * CurrencyConverter
 */
package com.learning.java.chapter3;

import java.io.IOException;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CurrencyConverter {
	private static final Logger logger = System.getLogger(CurrencyConverter.class.getName());
    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3))
            .build();

    public Optional<Double> fetchInrToUsdRate() {
    	Optional<Double> rate = Optional.empty();  // Default fallback
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.exchangerate.host/latest?base=INR&symbols=USD"))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            int statusCode = response.statusCode();
            if (statusCode >= 200 && statusCode < 300)
            {
                String body = response.body();
                Pattern pattern = Pattern.compile("\"USD\"\\s*:\\s*(\\d+(\\.\\d+)?)");
                Matcher matcher = pattern.matcher(body);

                if (matcher.find()) {
                    String rateStr = matcher.group(1);
                    rate = Optional.of(Double.parseDouble(rateStr));
                } else {
                    logger.log(Level.WARNING, "USD rate not found in API response");
                }
            } 
            else if (statusCode >= 300 && statusCode < 400) {
                logger.log(Level.WARNING, "Redirect received: {0}", statusCode);
            }
            else if (statusCode >= 400 && statusCode < 500) {
                logger.log(Level.WARNING, "Client error: {0}", statusCode);
            } else if (statusCode >= 500) {
                logger.log(Level.ERROR, "Server error: {0}", statusCode);
            }

        } catch (HttpTimeoutException e) {
            logger.log(Level.WARNING, "Currency API timeout: {0}", e.getMessage());
        } catch (InterruptedException e) {
        	Thread.currentThread().interrupt(); // Restore interrupted status
            logger.log(Level.ERROR, "Request interrupted: {0}", e.getMessage());
        }
        catch (IOException e) {
            logger.log(Level.ERROR, "Network error during currency fetch: {0}", e.getMessage());
        }
        
        return rate;
    }
}
