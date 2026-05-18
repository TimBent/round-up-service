package org.example.adapters;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.adapters.out.StarlingAPISavingsGoalAdapter;
import org.example.domain.enums.Currency;
import org.example.domain.model.CurrencyAndAmount;
import org.example.domain.model.TransferAmount;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.UUID;


public class StarlingAPISavingsGoalAdapterTest {

    private UUID ACCOUNT_UID = UUID.randomUUID();
    private TransferAmount transferAmount = TransferAmount.builder()
            .withTarget(new CurrencyAndAmount(Currency.GBP,1000L))
            .withName("Saving for Wedding")
            .withCurrency(Currency.GBP)
            .withPhoto("")
            .build();

    private String jsonString = "{\"name\":\"Saving for Wedding\",\"currency\":\"GBP\",\"target\":{\"currency\":\"GBP\",\"minorUnits\":820},\"base64EncodedPhoto\":\"\"}";

    private HttpClient mockClient = mock(HttpClient.class);
    private HttpResponse<String> mockResponse = mock(HttpResponse.class);
    private ObjectMapper mockObjectMapper = mock(ObjectMapper.class);

    private StarlingAPISavingsGoalAdapter underTest = new StarlingAPISavingsGoalAdapter(mockClient, "accessToken", "https://api-sandbox.starlingbank.com", mockObjectMapper); // The class containing your method

    @Test
    public void should_ReturnSuccess_When_ApiReturns200() throws Exception {
        when(mockResponse.statusCode()).thenReturn(200);
        when(mockResponse.body()).thenReturn("Success");
        when(mockClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(mockResponse);
        when(mockObjectMapper.writeValueAsString(transferAmount)).thenReturn(jsonString);

        assertDoesNotThrow(() -> {
            underTest.transferFundsToSavingsGoals(ACCOUNT_UID.toString(), transferAmount);
        });

        // Verify the client was actually called
        verify(mockClient, times(1)).send(any(HttpRequest.class), any());
    }

    @Test
    public void should_ThrowException_When_ApiReturns403() throws Exception {
        when(mockResponse.statusCode()).thenReturn(403);
        when(mockClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(mockResponse);
        when(mockObjectMapper.writeValueAsString(transferAmount)).thenReturn(jsonString);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            underTest.transferFundsToSavingsGoals("invalid", transferAmount);
        });

        assertTrue(exception.getMessage().contains("Requests has been denied"));
    }
}