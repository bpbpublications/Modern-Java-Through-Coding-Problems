/**
 * Chapter 9: Web Scrapping & API Integration - API
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * OpenFigi API using HttpClient
 */
package com.learning.java.chapter9.API;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

public class OpenFigiAPI {

    static String openFigiBaseUrl = "https://api.openfigi.com";
    static String openFigiApiKey = System.getenv("OPENFIGI_API_KEY");
    static HttpClient client = HttpClient.newHttpClient();
    
    /**
     * Make search and mapping API requests and print the results to the console
     *
     * @param args Not used
     * @return void
     */
    public static void main(String[] args) throws Exception {
        // Search API request example
        String searchRequest = "{\"query\": \"MICROSOFT\"}";
        System.out.println("Making a search request: " + searchRequest);
        String searchResponse = makePostApiCall("/v3/search", searchRequest);
        System.out.println("Search response:");
        printPrettyJson(searchResponse);
 
        // Mapping API request example
        String mappingRequest = "[{\"idType\": \"ID_BB_GLOBAL\", \"idValue\": \"BBG000BLNNH6\", \"exchCode\": \"US\"}]";
        System.out.println("Making a mapping request: " + mappingRequest);
        String mappingResponse = makePostApiCall("/v3/mapping", mappingRequest);
        System.out.println("Mapping response:");
        printPrettyJson(mappingResponse);
       
    }
    
    /**
     * Make a http post api call to `api.openfigi.com`.
     *
     * @param path API endpoint, for example "/v3/search"
     * @param body HTTP post request body.
     * @return API response as string
     */
    public static String makePostApiCall(String path, String body) throws Exception {
        var requestBuilder = HttpRequest.newBuilder()
						                .uri(new URI(openFigiBaseUrl + path))
						                .header("Content-Type", "application/json")
						                .POST(HttpRequest.BodyPublishers.ofString(body));

        if (openFigiApiKey != null) {
            requestBuilder = requestBuilder.header("X-OPENFIGI-APIKEY", openFigiApiKey);
        }

        var request = requestBuilder.build();
        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
        return response.body();
    }
    
    public static void printPrettyJson(String json) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Object jsonObject = mapper.readValue(json, Object.class);
        ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();
        System.out.println(writer.writeValueAsString(jsonObject));
    }
}
