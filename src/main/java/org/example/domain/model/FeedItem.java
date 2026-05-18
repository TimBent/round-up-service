package org.example.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.example.domain.enums.*;

import java.util.UUID;

@JsonDeserialize
public class FeedItem {

        @JsonProperty
        private UUID feedItemUid;
        @JsonProperty
        private UUID categoryUid;
        @JsonProperty
        private CurrencyAndAmount amount;
        @JsonProperty
        private CurrencyAndAmount sourceAmount;
        @JsonProperty
        private TransactionDirection direction; // Enum: INBOUND, OUTBOUND
        @JsonProperty
        private String updatedAt;
        @JsonProperty
        private String transactionTime;
        @JsonProperty
        private String settlementTime;
        @JsonProperty
        private String retryAllocationUntilTime;
        @JsonProperty
        private TransactionSource source; // Enum: MASTER_CARD, etc.
        @JsonProperty
        private String sourceSubType;
        @JsonProperty
        private TransactionStatus transactionStatus; // Enum: PENDING, SETTLED, etc.
        @JsonProperty
        private UUID transactingApplicationUserUid;
        @JsonProperty
        private String counterPartyType;
        @JsonProperty
        private UUID counterPartyUid;
        @JsonProperty
        private String counterPartyName;
        @JsonProperty
        private UUID counterPartySubEntityUid;
        @JsonProperty
        private String counterPartySubEntityName;
        @JsonProperty
        private String counterPartySubEntityIdentifier;
        @JsonProperty
        private String counterPartySubEntitySubIdentifier;
        @JsonProperty
        private Double exchangeRate;
        @JsonProperty
        private Double totalFees;
        @JsonProperty
        private CurrencyAndAmount totalFeeAmount;
        @JsonProperty
        private String reference;
        @JsonProperty
        private CountryCode country;
        @JsonProperty
        private SpendingCategory spendingCategory;
        @JsonProperty
        private String userNote;
        @JsonProperty
        private Boolean hasAttachment;
        @JsonProperty
        private Boolean hasReceipt;
        @JsonProperty
        private BatchPaymentDetails batchPaymentDetails;

        public UUID getCategoryUid() {
                return categoryUid;
        }

        public void setCategoryUid(UUID categoryUid) {
                this.categoryUid = categoryUid;
        }

        public CurrencyAndAmount getSourceAmount() {
                return sourceAmount;
        }

        public void setSourceAmount(CurrencyAndAmount sourceAmount) {
                this.sourceAmount = sourceAmount;
        }

        public String getUpdatedAt() {
                return updatedAt;
        }

        public void setUpdatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
        }

        public String getTransactionTime() {
                return transactionTime;
        }

        public void setTransactionTime(String transactionTime) {
                this.transactionTime = transactionTime;
        }

        public String getSettlementTime() {
                return settlementTime;
        }

        public void setSettlementTime(String settlementTime) {
                this.settlementTime = settlementTime;
        }

        public String getRetryAllocationUntilTime() {
                return retryAllocationUntilTime;
        }

        public void setRetryAllocationUntilTime(String retryAllocationUntilTime) {
                this.retryAllocationUntilTime = retryAllocationUntilTime;
        }

        public TransactionSource getSource() {
                return source;
        }

        public void setSource(TransactionSource source) {
                this.source = source;
        }

        public String getSourceSubType() {
                return sourceSubType;
        }

        public void setSourceSubType(String sourceSubType) {
                this.sourceSubType = sourceSubType;
        }

        public UUID getTransactingApplicationUserUid() {
                return transactingApplicationUserUid;
        }

        public void setTransactingApplicationUserUid(UUID transactingApplicationUserUid) {
                this.transactingApplicationUserUid = transactingApplicationUserUid;
        }

        public String getCounterPartyType() {
                return counterPartyType;
        }

        public void setCounterPartyType(String counterPartyType) {
                this.counterPartyType = counterPartyType;
        }

        public UUID getCounterPartyUid() {
                return counterPartyUid;
        }

        public void setCounterPartyUid(UUID counterPartyUid) {
                this.counterPartyUid = counterPartyUid;
        }

        public String getCounterPartyName() {
                return counterPartyName;
        }

        public void setCounterPartyName(String counterPartyName) {
                this.counterPartyName = counterPartyName;
        }

        public UUID getCounterPartySubEntityUid() {
                return counterPartySubEntityUid;
        }

        public void setCounterPartySubEntityUid(UUID counterPartySubEntityUid) {
                this.counterPartySubEntityUid = counterPartySubEntityUid;
        }

        public String getCounterPartySubEntityName() {
                return counterPartySubEntityName;
        }

        public void setCounterPartySubEntityName(String counterPartySubEntityName) {
                this.counterPartySubEntityName = counterPartySubEntityName;
        }

        public String getCounterPartySubEntityIdentifier() {
                return counterPartySubEntityIdentifier;
        }

        public void setCounterPartySubEntityIdentifier(String counterPartySubEntityIdentifier) {
                this.counterPartySubEntityIdentifier = counterPartySubEntityIdentifier;
        }

        public String getCounterPartySubEntitySubIdentifier() {
                return counterPartySubEntitySubIdentifier;
        }

        public void setCounterPartySubEntitySubIdentifier(String counterPartySubEntitySubIdentifier) {
                this.counterPartySubEntitySubIdentifier = counterPartySubEntitySubIdentifier;
        }

        public Double getExchangeRate() {
                return exchangeRate;
        }

        public void setExchangeRate(Double exchangeRate) {
                this.exchangeRate = exchangeRate;
        }

        public Double getTotalFees() {
                return totalFees;
        }

        public void setTotalFees(Double totalFees) {
                this.totalFees = totalFees;
        }

        public CurrencyAndAmount getTotalFeeAmount() {
                return totalFeeAmount;
        }

        public void setTotalFeeAmount(CurrencyAndAmount totalFeeAmount) {
                this.totalFeeAmount = totalFeeAmount;
        }

        public String getReference() {
                return reference;
        }

        public void setReference(String reference) {
                this.reference = reference;
        }

        public CountryCode getCountry() {
                return country;
        }

        public void setCountry(CountryCode country) {
                this.country = country;
        }

        public SpendingCategory getSpendingCategory() {
                return spendingCategory;
        }

        public void setSpendingCategory(SpendingCategory spendingCategory) {
                this.spendingCategory = spendingCategory;
        }

        public String getUserNote() {
                return userNote;
        }

        public void setUserNote(String userNote) {
                this.userNote = userNote;
        }

        public Boolean getHasAttachment() {
                return hasAttachment;
        }

        public void setHasAttachment(Boolean hasAttachment) {
                this.hasAttachment = hasAttachment;
        }

        public Boolean getHasReceipt() {
                return hasReceipt;
        }

        public void setHasReceipt(Boolean hasReceipt) {
                this.hasReceipt = hasReceipt;
        }

        public UUID getFeedItemUid() { return feedItemUid; }
        public void setFeedItemUid(UUID feedItemUid) { this.feedItemUid = feedItemUid; }

        public CurrencyAndAmount getAmount() { return amount; }
        public void setAmount(CurrencyAndAmount amount) { this.amount = amount; }

        public TransactionDirection getDirection() { return direction; }
        public void setDirection(TransactionDirection direction) { this.direction = direction; }

        public TransactionStatus getStatus() { return transactionStatus; }
        public void setStatus(TransactionStatus transactionStatus) { this.transactionStatus = transactionStatus; }

        public boolean isOutbound() {
            return TransactionDirection.OUT.equals(this.direction);
        }

        public boolean isSettled() {
            return "SETTLED".equals(this.transactionStatus);
        }

}
