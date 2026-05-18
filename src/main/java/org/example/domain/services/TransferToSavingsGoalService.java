package org.example.domain.services;

import lombok.extern.slf4j.Slf4j;
import org.example.adapters.out.StarlingAPIAccountsAdapter;
import org.example.domain.enums.Currency;
import org.example.domain.model.Account;
import org.example.domain.model.CurrencyAndAmount;
import org.example.domain.model.TransferAmount;
import org.example.domain.ports.out.SavingsGoalRepository;

public class TransferToSavingsGoalService {

    private SavingsGoalRepository savingsGoalRepository;

    public TransferToSavingsGoalService(SavingsGoalRepository savingsGoalRepository, StarlingAPIAccountsAdapter starlingAPIAccountsAdapter) {
        this.savingsGoalRepository = savingsGoalRepository;
    }

    public void sendTransferAmountToSavingsGoal(Account account, Long amount) throws Exception {
        TransferAmount transferAmount = setTransferAmount(account, amount);
        savingsGoalRepository.transferFundsToSavingsGoals(account.getAccountUid(), transferAmount);
    }

    private TransferAmount setTransferAmount(Account account, Long amount) {
        Currency currency = account.getCurrency();

        return TransferAmount.builder()
                .withCurrency(currency)
                .withTarget(new CurrencyAndAmount(currency, amount))
                .withPhoto("")
                .withName("Saving for Wedding")
                .build();
    }

}
