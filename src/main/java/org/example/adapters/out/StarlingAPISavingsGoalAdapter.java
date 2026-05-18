package org.example.adapters.out;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.example.domain.model.TransferAmount;
import org.example.domain.ports.out.SavingsGoalRepository;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.logging.Logger;


public class StarlingAPISavingsGoalAdapter implements SavingsGoalRepository {

    private final HttpClient httpClient;
    private final String accessToken;
    private final String baseUrl;
    private final ObjectMapper objectMapper;
    private Logger logger;

    public StarlingAPISavingsGoalAdapter(HttpClient httpClient, String accessToken, String baseUrl, ObjectMapper objectMapper) {
        this.httpClient = httpClient;
        this.accessToken = accessToken;
        this.baseUrl = baseUrl;
        this.objectMapper = objectMapper;
    }

    @Override
    public void transferFundsToSavingsGoals(String accountUuid, TransferAmount amount) throws Exception{
        String url = String.format( "%s/api/v2/account/%s/savings-goals", baseUrl, accountUuid);
        //Create request payload
        String jsonBody = objectMapper.writeValueAsString(amount);

        System.out.println(jsonBody);
        //Build request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + accessToken)
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        System.out.println(request.toString());

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() == 200) {
                System.out.println(response.body());
            } else {
                throw new RuntimeException("Requests has been denied");
            }
        } catch ( Exception e ) {
            throw new RuntimeException("Requests has been denied " + e.getMessage() );
        }
    }
}
