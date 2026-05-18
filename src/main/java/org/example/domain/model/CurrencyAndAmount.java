package org.example.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.example.domain.enums.Currency;

import java.math.BigDecimal;

@JsonDeserialize
@JsonSerialize
public class CurrencyAndAmount {

    @JsonProperty
    private Currency currency;
    @JsonProperty
    private Long minorUnits;

    public CurrencyAndAmount() {
    }

    public CurrencyAndAmount(Currency currency, Long minorUnits) {
        this.currency = currency;
        this.minorUnits = minorUnits;
    }

    public Currency getCurrency() { return currency; }

    public void setCurrency(Currency currency) { this.currency = currency; }

    public Long getMinorUnits() { return minorUnits; }
    public void setMinorUnits(Long minorUnits) { this.minorUnits = minorUnits; }
}