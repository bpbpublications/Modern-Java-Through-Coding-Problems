package com.learning.java.chapter5.json;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PaymentGatewayConnector {

    private final ObjectMapper objectMapper = new ObjectMapper();

    // Simulated JSON response from payment API
    public PaymentResponse fetchPaymentDetailsFromAPI() throws IOException
    {
        String jsonResponse = """
        {
            "transactionId": "TXN123456",
            "amount": 950.75,
            "currency": "INR",
            "status": "SUCCESS"
        }
        """;

        try 
        {
            return objectMapper.readValue(jsonResponse, PaymentResponse.class);
        } 
        catch (IOException e) 
        {
        	System.err.println("Error fetching payment details: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public String createPaymentRequestAsJson(PaymentRequest request) throws IOException
    {
        try 
        {
            return objectMapper.writeValueAsString(request);
        } 
        catch (IOException e)
        {
        	System.err.println("Error creating payment details: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
