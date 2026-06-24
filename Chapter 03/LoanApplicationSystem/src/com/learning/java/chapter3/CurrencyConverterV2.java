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

public class CurrencyConverterV2 {
    private static final Logger logger = System.getLogger(CurrencyConverterV2.class.getName());
    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3))
            .build();

    private static final int MAX_RETRIES = 3;
    private static final Duration RETRY_DELAY = Duration.ofMillis(500);
    private static final double FALLBACK_RATE = 0.012;  // Fallback INR to USD rate

    public Optional<Double> fetchInrToUsdRate() {
        Optional<Double> rate = Optional.empty();
        String url = "https://api.exchangerate.host/latest?base=INR&symbols=USD";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                int statusCode = response.statusCode();

                if (statusCode >= 200 && statusCode < 300) {
                    String body = response.body();
                    Pattern pattern = Pattern.compile("\"USD\"\\s*:\\s*(\\d+(\\.\\d+)?)");
                    Matcher matcher = pattern.matcher(body);

                    if (matcher.find()) {
                        String rateStr = matcher.group(1);
                        rate = Optional.of(Double.parseDouble(rateStr));
                        logger.log(Level.INFO, "Currency rate fetched successfully on attempt {0}", attempt);
                        break;
                    } else {
                        logger.log(Level.WARNING, "Attempt {0}: USD rate not found in response body", attempt);
                    }

                } else if (statusCode >= 500) {
                    logger.log(Level.WARNING, "Attempt {0}: Server error {1}", attempt, statusCode);
                } else {
                    logger.log(Level.WARNING, "Attempt {0}: Non-retryable error {1}", attempt, statusCode);
                    break;
                }

            } catch (HttpTimeoutException e) {
                logger.log(Level.WARNING, "Attempt {0}: Timeout - {1}", attempt, e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.log(Level.ERROR, "Attempt {0}: Interrupted - {1}", attempt, e.getMessage());
                break;
            } catch (IOException e) {
                logger.log(Level.WARNING, "Attempt {0}: Network failure - {1}", attempt, e.getMessage());
            }

            try {
                Thread.sleep(RETRY_DELAY.toMillis());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.log(Level.ERROR, "Retry sleep interrupted");
                break;
            }
        }

        if (rate.isEmpty()) {
            logger.log(Level.WARNING, "All attempts failed. Using fallback rate: {0}", FALLBACK_RATE);
            rate = Optional.of(FALLBACK_RATE);
        }

        return rate;
    }
}

