package com.learning.java.chapter5.json;

import java.io.IOException;

public class RunPaymentGateway {
    public static void main(String[] args) 
    {
        PaymentGatewayConnector connector = new PaymentGatewayConnector();

        System.out.println("**** Banking Payment Gateway ****");

        /*
         * The JSON response represents the reply from the external payment gateway
         */
        PaymentResponse response = null;
		try 
		{
			response = connector.fetchPaymentDetailsFromAPI();
		}
        catch (IOException e)
        {
            System.err.println("fetching details failed: " + e.getMessage());
            System.exit(0);
        }
        System.out.println("Received from API: " + response);

        /*
         * Initiate a payment transaction to the external payment gateway
         * Simulate a client-side request body
         */
        PaymentRequest request = new PaymentRequest();
        request.setAccountNumber("ACC998877");
        request.setAmount(1500.00);
        request.setCurrency("INR");

        String requestJson = null;
		try 
		{
			requestJson = connector.createPaymentRequestAsJson(request);
		} 
        catch (IOException e)
        {
            System.err.println("Creattion of payment failed: " + e.getMessage());
        }
        System.out.println("Sending to API: " + requestJson);
    }
}
