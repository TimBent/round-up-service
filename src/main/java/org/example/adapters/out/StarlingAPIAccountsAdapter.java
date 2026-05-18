package org.example.adapters.out;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.domain.exceptions.ExternalApiServiceException;
import org.example.domain.model.Account;
import org.example.domain.model.Accounts;
import org.example.domain.ports.out.AccountRepository;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.stream.Collectors;

public class StarlingAPIAccountsAdapter implements AccountRepository {

    private HttpClient httpClient;
    private String baseUrl;
    private String accessToken;
    private ObjectMapper objectMapper;

    public StarlingAPIAccountsAdapter(HttpClient httpClient, String baseUrl, String accessToken, ObjectMapper objectMapper) {
        this.httpClient = httpClient;
        this.baseUrl = baseUrl;
        this.accessToken = accessToken;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<Account> getAccounts() {
        String url = String.format("%s/api/v2/accounts", baseUrl);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + accessToken)
                .GET()
                .build();

        System.out.println(request.uri());
        System.out.println(request.headers());

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200 ) { //Success Response
                Accounts accounts = objectMapper.readValue(response.body(), new TypeReference<Accounts>() {});
                System.out.println(response.body());
                return accounts.getAccount();
            } else {
                throw new ExternalApiServiceException("API call failed with status: " + response.statusCode());
            }

        } catch (Exception | ExternalApiServiceException e ) {
            throw new RuntimeException("No response from API call: " + e.getMessage());
        }
    }

    @Override
    public Account getPrimaryAccount() {
        return getAccounts().stream()
                .filter( a -> a.getAccountType().equals("PRIMARY"))
                .collect(Collectors.toList())
                .get(0);
    }


}
