package org.example.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.adapters.out.StarlingAPIAccountsAdapter;
import org.example.adapters.out.StarlingAPITransactionAdapter;
import org.example.adapters.out.StarlingAPISavingsGoalAdapter;
import org.example.domain.helpers.RoundUpCalculator;
import org.example.domain.services.RoundUpService;
import org.example.domain.services.TransferToSavingsGoalService;

import java.net.http.HttpClient;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Hello world!
 *
 */
public class RoundUpApp
{
    public static void main( String[] args )
    {
        AppConfig config = new AppConfig();

        String baseURL = config.get("starling.api.base.url");
        String accessToken = config.get("starling.api.acces.token");

        if (accessToken == null || accessToken.isBlank()) {
            throw new IllegalStateException("STARLING_ACCESS_TOKEN is not set");
        }

        HttpClient httpClient = HttpClient.newBuilder().build();
        ObjectMapper objectMapper = new ObjectMapper();

        StarlingAPITransactionAdapter starlingAPITransactionAdapter = new StarlingAPITransactionAdapter(httpClient, baseURL, accessToken, objectMapper);
        StarlingAPIAccountsAdapter starlingAPIAccountsAdapter = new StarlingAPIAccountsAdapter(httpClient, baseURL, accessToken, objectMapper);
        StarlingAPISavingsGoalAdapter starlingAPITransferAdapter = new StarlingAPISavingsGoalAdapter(httpClient, accessToken, baseURL, objectMapper);

        RoundUpCalculator roundUpCalculator = new RoundUpCalculator();

        RoundUpService roundUpService = new RoundUpService(starlingAPITransactionAdapter, starlingAPIAccountsAdapter, roundUpCalculator);
        TransferToSavingsGoalService transferToSavingsGoalService = new TransferToSavingsGoalService(starlingAPITransferAdapter, starlingAPIAccountsAdapter);

        try {
            Long roundup = roundUpService.roundUpForTheWeek(Instant.now().minus(7, ChronoUnit.DAYS), Instant.now());
            if(roundup != 0){
                transferToSavingsGoalService.sendTransferAmountToSavingsGoal(starlingAPIAccountsAdapter.getPrimaryAccount(), roundup);
            }
            System.out.println("Rounded up value equals = " + roundup);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
