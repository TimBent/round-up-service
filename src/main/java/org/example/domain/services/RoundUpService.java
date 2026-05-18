package org.example.domain.services;

import org.example.domain.helpers.RoundUpCalculator;
import org.example.domain.model.Account;
import org.example.domain.model.FeedItem;
import org.example.domain.ports.out.AccountRepository;
import org.example.domain.ports.out.TransactionRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class RoundUpService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final RoundUpCalculator calculator;

    public RoundUpService(TransactionRepository transactionRepository, AccountRepository accountRepository, RoundUpCalculator calculator) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.calculator = calculator;
    }

    public Long roundUpForTheWeek(Instant startTime, Instant endTime) throws Exception {
        String accountUuid = getPrimaryAccount().getAccountUid();

        List<FeedItem> feedItems = getSettledTransactionsFromAnAccount(UUID.fromString(accountUuid), startTime, endTime);

        List<Long> amounts = feedItems.stream()
                .map(t->t.getAmount().getMinorUnits())
                .collect(Collectors.toList());

        return roundUpSettledTransactions(amounts);
    }

    private Account getPrimaryAccount() {
        Account account = accountRepository.getPrimaryAccount();
        return account;
    }

    private List<FeedItem> getSettledTransactionsFromAnAccount(UUID accountId, Instant minTS, Instant maxTS) throws Exception {
        List<FeedItem> feedItems = transactionRepository.getSettledTransactions(accountId, minTS, maxTS);
        return feedItems;
    }

    private Long roundUpSettledTransactions(List<Long> transactions) {
        return calculator.getRoundedUpValue(transactions);
    }


}
