package com.trackingsharetransactions.entity;

import java.io.Serializable;

public class SalesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int salesTransactionId;

	private String salesDetails;

	private TransactionsEntity transactionsEntity;

	public int getSalesTransactionId() {
		return salesTransactionId;
	}

	public void setSalesTransactionId(int salesTransactionId) {
		this.salesTransactionId = salesTransactionId;
	}

	public String getSalesDetails() {
		return salesDetails;
	}

	public void setSalesDetails(String salesDetails) {
		this.salesDetails = salesDetails;
	}

	public TransactionsEntity getTransactionsEntity() {
		return transactionsEntity;
	}

	public void setTransactionsEntity(TransactionsEntity transactionsEntity) {
		this.transactionsEntity = transactionsEntity;
	}

	@Override
	public String toString() {
		return "SalesEntity{" +
			(salesTransactionId != 0 ? "salesTransactionId=" + salesTransactionId + "," : "") +
			(salesDetails != null ? " salesDetails=" + salesDetails + "," : "") +
			(transactionsEntity != null ? " transactionsEntity=" + transactionsEntity + "," : "") +
			"}";
	}

}