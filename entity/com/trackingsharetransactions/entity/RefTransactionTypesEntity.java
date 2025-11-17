package com.trackingsharetransactions.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefTransactionTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String transactionTypeCode;

	private String transactionTypeDescription;

	private ArrayList<TransactionsEntity> transactionsList;

	public String getTransactionTypeCode() {
		return transactionTypeCode;
	}

	public void setTransactionTypeCode(String transactionTypeCode) {
		this.transactionTypeCode = transactionTypeCode;
	}

	public String getTransactionTypeDescription() {
		return transactionTypeDescription;
	}

	public void setTransactionTypeDescription(String transactionTypeDescription) {
		this.transactionTypeDescription = transactionTypeDescription;
	}

	public ArrayList<TransactionsEntity> getTransactionsList() {
		return transactionsList;
	}

	public void setTransactionsList(ArrayList<TransactionsEntity> transactionsList) {
		this.transactionsList = transactionsList;
	}

	@Override
	public String toString() {
		return "RefTransactionTypesEntity{" +
			(transactionTypeCode != null ? " transactionTypeCode=" + transactionTypeCode + "," : "") +
			(transactionTypeDescription != null ? " transactionTypeDescription=" + transactionTypeDescription + "," : "") +
			(transactionsList != null ? " transactionsList=" + transactionsList + "," : "") +
			"}";
	}

}