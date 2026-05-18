package org.example.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchPaymentDetails {

    @JsonProperty
    private String batchPaymentUid;

    @JsonProperty
    private BatchPaymentType batchPaymentType;

    public enum BatchPaymentType {
        BULK_PAYMENT
    }
}
