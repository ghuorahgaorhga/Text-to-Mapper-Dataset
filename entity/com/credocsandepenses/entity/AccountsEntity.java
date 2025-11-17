package com.credocsandepenses.entity;

import java.io.Serializable;

public class AccountsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int accountId;

	private int statementId;

	private String accountDetails;

	private StatementsEntity statementsEntity;

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public int getStatementId() {
		return statementId;
	}

	public void setStatementId(int statementId) {
		this.statementId = statementId;
	}

	public String getAccountDetails() {
		return accountDetails;
	}

	public void setAccountDetails(String accountDetails) {
		this.accountDetails = accountDetails;
	}

	public StatementsEntity getStatementsEntity() {
		return statementsEntity;
	}

	public void setStatementsEntity(StatementsEntity statementsEntity) {
		this.statementsEntity = statementsEntity;
	}

	@Override
	public String toString() {
		return "AccountsEntity{" +
			(accountId != 0 ? "accountId=" + accountId + "," : "") +
			(statementId != 0 ? "statementId=" + statementId + "," : "") +
			(accountDetails != null ? " accountDetails=" + accountDetails + "," : "") +
			(statementsEntity != null ? " statementsEntity=" + statementsEntity + "," : "") +
			"}";
	}

}