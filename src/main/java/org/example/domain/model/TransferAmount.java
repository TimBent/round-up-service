package org.example.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.example.domain.enums.Currency;

@JsonSerialize
public class TransferAmount {

    @JsonProperty
    private String name;
    @JsonProperty
    private Currency currency;
    @JsonProperty
    private CurrencyAndAmount target;
    @JsonProperty
    private String base64EncodedPhoto;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public CurrencyAndAmount getTarget() {
        return target;
    }

    public void setTarget(CurrencyAndAmount target) {
        this.target = target;
    }

    public String getBase64EncodedPhoto() {
        return base64EncodedPhoto;
    }

    public void setBase64EncodedPhoto(String base64EncodedPhoto) {
        this.base64EncodedPhoto = base64EncodedPhoto;
    }

    private TransferAmount(Builder builder) {
        this.name = builder.name;
        this.currency = builder.currency;
        this.target = builder.target;
        this.base64EncodedPhoto = builder.base64EncodedPhoto;
    }

    public static class Builder {
        private String name;
        private Currency currency;
        private CurrencyAndAmount target;
        private String base64EncodedPhoto;

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withCurrency(Currency currency) {
            this.currency = currency;
            return this;
        }

        public Builder withTarget(CurrencyAndAmount target) {
            this.target = target;
            return this;
        }

        public Builder withPhoto(String base64EncodedPhoto) {
            this.base64EncodedPhoto = base64EncodedPhoto;
            return this;
        }

        public TransferAmount build() {
            if (target == null) {
                throw new IllegalStateException("Target (Currency and Amount) is required.");
            }
            return new TransferAmount(this);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
