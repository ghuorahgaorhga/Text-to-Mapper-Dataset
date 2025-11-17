package com.customerscardtransactions.entity;

import java.io.Serializable;

public class FinancialTransactionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int transactionId;

	private int previousTransactionId;

	private int accountId;

	private int cardId;

	private String transactionType;

	private String transactionDate;

	private Double transactionAmount;

	private String transactionComment;

	private String otherTransactionDetails;

	private AccountsEntity accountsEntity;

	private CustomersCardsEntity customersCardsEntity;

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getPreviousTransactionId() {
		return previousTransactionId;
	}

	public void setPreviousTransactionId(int previousTransactionId) {
		this.previousTransactionId = previousTransactionId;
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public int getCardId() {
		return cardId;
	}

	public void setCardId(int cardId) {
		this.cardId = cardId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public Double getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(Double transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public String getTransactionComment() {
		return transactionComment;
	}

	public void setTransactionComment(String transactionComment) {
		this.transactionComment = transactionComment;
	}

	public String getOtherTransactionDetails() {
		return otherTransactionDetails;
	}

	public void setOtherTransactionDetails(String otherTransactionDetails) {
		this.otherTransactionDetails = otherTransactionDetails;
	}

	public AccountsEntity getAccountsEntity() {
		return accountsEntity;
	}

	public void setAccountsEntity(AccountsEntity accountsEntity) {
		this.accountsEntity = accountsEntity;
	}

	public CustomersCardsEntity getCustomersCardsEntity() {
		return customersCardsEntity;
	}

	public void setCustomersCardsEntity(CustomersCardsEntity customersCardsEntity) {
		this.customersCardsEntity = customersCardsEntity;
	}

	@Override
	public String toString() {
		return "FinancialTransactionsEntity{" +
			(transactionId != 0 ? "transactionId=" + transactionId + "," : "") +
			(previousTransactionId != 0 ? "previousTransactionId=" + previousTransactionId + "," : "") +
			(accountId != 0 ? "accountId=" + accountId + "," : "") +
			(cardId != 0 ? "cardId=" + cardId + "," : "") +
			(transactionType != null ? " transactionType=" + transactionType + "," : "") +
			(transactionDate != null ? " transactionDate=" + transactionDate + "," : "") +
			(transactionAmount != null ? " transactionAmount=" + transactionAmount + "," : "") +
			(transactionComment != null ? " transactionComment=" + transactionComment + "," : "") +
			(otherTransactionDetails != null ? " otherTransactionDetails=" + otherTransactionDetails + "," : "") +
			(accountsEntity != null ? " accountsEntity=" + accountsEntity + "," : "") +
			(customersCardsEntity != null ? " customersCardsEntity=" + customersCardsEntity + "," : "") +
			"}";
	}

}