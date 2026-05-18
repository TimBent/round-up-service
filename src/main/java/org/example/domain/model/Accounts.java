package org.example.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.util.List;

@JsonDeserialize
public class Accounts {

    @JsonProperty
    List<Account> accounts;
    public Accounts(List<Account> accounts) {
        this.accounts = accounts;
    }
    public List<Account> getAccount() {
        return accounts;
    }

    public void setAccount(List<Account> accounts) {
        this.accounts = accounts;
    }

}
