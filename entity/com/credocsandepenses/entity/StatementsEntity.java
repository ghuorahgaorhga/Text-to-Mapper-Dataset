package com.credocsandepenses.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StatementsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int statementId;

	private String statementDetails;

	private DocumentsEntity documentsEntity;

	private ArrayList<AccountsEntity> accountsList;

	public int getStatementId() {
		return statementId;
	}

	public void setStatementId(int statementId) {
		this.statementId = statementId;
	}

	public String getStatementDetails() {
		return statementDetails;
	}

	public void setStatementDetails(String statementDetails) {
		this.statementDetails = statementDetails;
	}

	public DocumentsEntity getDocumentsEntity() {
		return documentsEntity;
	}

	public void setDocumentsEntity(DocumentsEntity documentsEntity) {
		this.documentsEntity = documentsEntity;
	}

	public ArrayList<AccountsEntity> getAccountsList() {
		return accountsList;
	}

	public void setAccountsList(ArrayList<AccountsEntity> accountsList) {
		this.accountsList = accountsList;
	}

	@Override
	public String toString() {
		return "StatementsEntity{" +
			(statementId != 0 ? "statementId=" + statementId + "," : "") +
			(statementDetails != null ? " statementDetails=" + statementDetails + "," : "") +
			(documentsEntity != null ? " documentsEntity=" + documentsEntity + "," : "") +
			(accountsList != null ? " accountsList=" + accountsList + "," : "") +
			"}";
	}

}