package org.example.adapters;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.adapters.out.StarlingAPIAccountsAdapter;
import org.example.domain.enums.Currency;
import org.example.domain.model.Account;
import org.example.domain.model.Accounts;
import org.junit.Test;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

public class StarlingAPIAccountsAdapterTest {

    private UUID ACCOUNT_UID = UUID.randomUUID();
    private Account account = Account.builder()
            .withAccountUid("22ae2b87-8bb1-4322-a46e-fee1b18383b9")
            .withAccountType("PRIMARY")
            .withDefaultCategory("22ae600e-291b-4694-be18-95fc6787088d")
            .withCurrency(Currency.GBP)
            .withCreatedAt("2025-12-18T15:42:38.661Z")
            .withName("Personal")
            .build();
    private Accounts ACCOUNTS = new Accounts(List.of(account));

    private HttpClient mockHttpClient = mock(HttpClient.class);
    private HttpResponse<String> mockResponse = mock(HttpResponse.class);
    private ObjectMapper mockObjectMapper = mock(ObjectMapper.class);

    private StarlingAPIAccountsAdapter underTest = new StarlingAPIAccountsAdapter(mockHttpClient, "https://example.com","accessToken",  mockObjectMapper); // The class containing your method

    @Test
    public void getAccounts_ShouldReturnList_WhenApiReturns200() throws Exception {
        String jsonResponse = "{\"accounts\":[{\"accountUid\":\"22ae2b87-8bb1-4322-a46e-fee1b18383b9\",\"accountType\":\"PRIMARY\",\"defaultCategory\":\"22ae600e-291b-4694-be18-95fc6787088d\",\"currency\":\"GBP\",\"createdAt\":\"2025-12-18T15:42:38.661Z\",\"name\":\"Personal\"}]}";

        when(mockResponse.statusCode()).thenReturn(200);
        when(mockResponse.body()).thenReturn(jsonResponse);
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(mockResponse);
        when(mockObjectMapper.readValue(anyString(), any(TypeReference.class))).thenReturn(ACCOUNTS);

        List<Account> expectedAccounts = underTest.getAccounts();

        assertNotNull(expectedAccounts);
        assertEquals(1, expectedAccounts.size());
        assertEquals("22ae2b87-8bb1-4322-a46e-fee1b18383b9", expectedAccounts.get(0).getAccountUid());

        verify(mockHttpClient).send(argThat(request ->
                request.headers().firstValue("Authorization").orElse("").equals("Bearer accessToken")
        ), any());
    }

    @Test
    public void getPrimaryAccount_ShouldFilterCorrectly() throws Exception {
        String jsonResponse = "{\"accounts\":[{\"accountUid\":\"22ae2b87-8bb1-4322-a46e-fee1b18383b9\",\"accountType\":\"PRIMARY\",\"defaultCategory\":\"22ae600e-291b-4694-be18-95fc6787088d\",\"currency\":\"GBP\",\"createdAt\":\"2025-12-18T15:42:38.661Z\",\"name\":\"Personal\"}]}";

        when(mockResponse.statusCode()).thenReturn(200);
        when(mockResponse.body()).thenReturn(jsonResponse);
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(mockResponse);
        when(mockObjectMapper.readValue(anyString(), any(TypeReference.class))).thenReturn(ACCOUNTS);

        Account primary = underTest.getPrimaryAccount();

        assertEquals("22ae2b87-8bb1-4322-a46e-fee1b18383b9", primary.getAccountUid());
        assertEquals("PRIMARY", primary.getAccountType());
    }

    @Test
    public void getAccounts_ShouldThrowException_WhenApiReturns401() throws Exception {
        when(mockResponse.statusCode()).thenReturn(401);
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(mockResponse);

        assertThrows(RuntimeException.class, () -> underTest.getAccounts());
    }
}