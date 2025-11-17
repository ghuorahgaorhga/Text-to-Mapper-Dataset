package com.customersandinvoices.entity;

import java.io.Serializable;

public class FinancialTransactionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int transactionId;

	private int accountId;

	private int invoiceNumber;

	private String transactionType;

	private String transactionDate;

	private Double transactionAmount;

	private String transactionComment;

	private String otherTransactionDetails;

	private AccountsEntity accountsEntity;

	private InvoicesEntity invoicesEntity;

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public int getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(int invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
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

	public InvoicesEntity getInvoicesEntity() {
		return invoicesEntity;
	}

	public void setInvoicesEntity(InvoicesEntity invoicesEntity) {
		this.invoicesEntity = invoicesEntity;
	}

	@Override
	public String toString() {
		return "FinancialTransactionsEntity{" +
			(transactionId != 0 ? "transactionId=" + transactionId + "," : "") +
			(accountId != 0 ? "accountId=" + accountId + "," : "") +
			(invoiceNumber != 0 ? "invoiceNumber=" + invoiceNumber + "," : "") +
			(transactionType != null ? " transactionType=" + transactionType + "," : "") +
			(transactionDate != null ? " transactionDate=" + transactionDate + "," : "") +
			(transactionAmount != null ? " transactionAmount=" + transactionAmount + "," : "") +
			(transactionComment != null ? " transactionComment=" + transactionComment + "," : "") +
			(otherTransactionDetails != null ? " otherTransactionDetails=" + otherTransactionDetails + "," : "") +
			(accountsEntity != null ? " accountsEntity=" + accountsEntity + "," : "") +
			(invoicesEntity != null ? " invoicesEntity=" + invoicesEntity + "," : "") +
			"}";
	}

}