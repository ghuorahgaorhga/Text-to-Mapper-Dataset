package com.customersandinvoices.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AccountsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int accountId;

	private int customerId;

	private String dateAccountOpened;

	private String accountName;

	private String otherAccountDetails;

	private CustomersEntity customersEntity;

	private ArrayList<FinancialTransactionsEntity> financialTransactionsList;

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getDateAccountOpened() {
		return dateAccountOpened;
	}

	public void setDateAccountOpened(String dateAccountOpened) {
		this.dateAccountOpened = dateAccountOpened;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getOtherAccountDetails() {
		return otherAccountDetails;
	}

	public void setOtherAccountDetails(String otherAccountDetails) {
		this.otherAccountDetails = otherAccountDetails;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ArrayList<FinancialTransactionsEntity> getFinancialTransactionsList() {
		return financialTransactionsList;
	}

	public void setFinancialTransactionsList(ArrayList<FinancialTransactionsEntity> financialTransactionsList) {
		this.financialTransactionsList = financialTransactionsList;
	}

	@Override
	public String toString() {
		return "AccountsEntity{" +
			(accountId != 0 ? "accountId=" + accountId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(dateAccountOpened != null ? " dateAccountOpened=" + dateAccountOpened + "," : "") +
			(accountName != null ? " accountName=" + accountName + "," : "") +
			(otherAccountDetails != null ? " otherAccountDetails=" + otherAccountDetails + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(financialTransactionsList != null ? " financialTransactionsList=" + financialTransactionsList + "," : "") +
			"}";
	}

}