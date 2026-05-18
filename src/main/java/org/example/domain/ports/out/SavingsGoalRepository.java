package org.example.domain.ports.out;

import org.example.domain.model.TransferAmount;

public interface SavingsGoalRepository {

    void transferFundsToSavingsGoals(String accountUuid, TransferAmount amount) throws Exception;
}
