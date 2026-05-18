package org.example.domain.ports.out;

import org.example.domain.model.FeedItem;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface TransactionRepository {

    /**
     * Retrieves all the transactions for an account in a given date range.
     * @param accountUid - The unique account Identifier
     * @param categoryUid - The category identifier
     * @param minTransactionTimeStamp
     * @param maxTransactionTimeStamp
     * @return The List of transactions for a given account
     */

    public List<FeedItem> getTransactions(
            UUID accountUid,
            UUID categoryUid,
            Instant minTransactionTimeStamp,
            Instant maxTransactionTimeStamp

    );

    /**
     * Retrieves all the settled transactions for an account in a given date range.
     *
     * @param accountUid              - The unique account Identifier
     * @param minTransactionTimeStamp
     * @param maxTransactionTimeStamp
     * @return The List of transactions for a given account
     */

    //I am assuming that we are looking for the settled transactions.
    public List<FeedItem> getSettledTransactions(
            UUID accountUid,
            Instant minTransactionTimeStamp,
            Instant maxTransactionTimeStamp

    ) throws Exception;
}
