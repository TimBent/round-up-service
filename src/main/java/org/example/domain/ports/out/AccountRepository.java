package org.example.domain.ports.out;

import org.example.domain.model.Account;

import java.util.List;

public interface AccountRepository {

    /**
     *
     * Get all accounts for a user
     *
     * @return the list of all accounts
     */
    List<Account> getAccounts();

    Account getPrimaryAccount();

}
