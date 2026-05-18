package org.example.adapters.out;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.domain.model.FeedItem;
import org.example.domain.model.FeedItems;
import org.example.domain.ports.out.TransactionRepository;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class StarlingAPITransactionAdapter implements TransactionRepository {

    private final HttpClient httpClient;
    private final String baseURL;
    private final String accessToken;
    private final ObjectMapper objectMapper;

    public StarlingAPITransactionAdapter( HttpClient httpClient, String baseURL, String accessToken, ObjectMapper objectMapper) {
        this.httpClient = httpClient;
        this.baseURL = baseURL;
        this.accessToken = accessToken;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<FeedItem> getTransactions(UUID accountUid, UUID categoryUid, Instant minTransactionTimeStamp, Instant maxTransactionTimeStamp) {
        return null;
    }

    @Override
    public List<FeedItem> getSettledTransactions(UUID accountUid, Instant minTransactionTimeStamp, Instant maxTransactionTimeStamp) throws Exception {
        //Use URL make request, wait for response from API
        String url = String.format(
                "%s/api/v2/feed/account/%s/settled-transactions-between?minTransactionTimestamp=%s&maxTransactionTimestamp=%s",
                baseURL,
                accountUid,
                minTransactionTimeStamp.toString(),
                maxTransactionTimeStamp.toString()
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + accessToken)
                .GET()
                .build();

        System.out.println(request.uri());
        System.out.println(request.headers());

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200){
                System.out.println(response.body());
                return objectMapper.readValue(response.body(), new TypeReference<FeedItems>() {}).getFeedItems();
            } else {
                throw new RuntimeException("API error: Status " + response.statusCode() + " - " + response.body());
            }
        } catch (Exception e) {
            throw new RuntimeException( "TransactionAdapter Exception Thrown " + e.getMessage());
        }
    }



}
