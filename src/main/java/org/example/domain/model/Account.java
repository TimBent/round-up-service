package org.example.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.example.domain.enums.Currency;

@JsonDeserialize
public class Account {

   @JsonProperty
   String accountUid;
   @JsonProperty
   String accountType;
   @JsonProperty
   String defaultCategory;
   @JsonProperty
   Currency currency;
   @JsonProperty
   String createdAt;
   @JsonProperty
   String name;

   private Account(Builder builder) {
      this.accountUid = builder.accountUid;
      this.accountType = builder.accountType;
      this.defaultCategory = builder.defaultCategory;
      this.currency = builder.currency;
      this.createdAt = builder.createdAt;
      this.name = builder.name;
   }
   public static Builder builder() {
      return new Builder();
   }
   public static class Builder {
      private String accountUid;
      private String accountType;
      private String defaultCategory;
      private Currency currency;
      private String createdAt;
      private String name;
      public Builder withAccountUid(String accountUid) {
         this.accountUid = accountUid; return this;
      }
      public Builder withAccountType(String accountType) {
         this.accountType = accountType; return this;
      }

      public Builder withDefaultCategory(String defaultCategory) { this.defaultCategory = defaultCategory; return this; }
      public Builder withCurrency(Currency currency) { this.currency = currency; return this; }
      public Builder withCreatedAt(String createdAt) { this.createdAt = createdAt; return this; }
      public Builder withName(String name) { this.name = name; return this; }
      public Account build() { return new Account(this); }
   }
   public String getAccountUid() {
      return accountUid;
   }

   public void setAccountUuid(String accountUid) {
      this.accountUid = accountUid;
   }
   public String getAccountType() {
      return accountType;
   }

   public void setAccountType(String accountType) {
      this.accountType = accountType;
   }

   public String getDefaultCategory() {
      return defaultCategory;
   }

   public void setDefaultCategory(String defaultCategory) {
      this.defaultCategory = defaultCategory;
   }

   public Currency getCurrency() {
      return currency;
   }

   public void setCurrency(Currency currency) {
      this.currency = currency;
   }

   public String getCreatedAt() {
      return createdAt;
   }

   public void setCreatedAt(String createdAt) {
      this.createdAt = createdAt;
   }

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }
}
