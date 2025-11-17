package com.trackingsharetransactions.entity;

import java.io.Serializable;

public class PurchasesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int purchaseTransactionId;

	private String purchaseDetails;

	private TransactionsEntity transactionsEntity;

	public int getPurchaseTransactionId() {
		return purchaseTransactionId;
	}

	public void setPurchaseTransactionId(int purchaseTransactionId) {
		this.purchaseTransactionId = purchaseTransactionId;
	}

	public String getPurchaseDetails() {
		return purchaseDetails;
	}

	public void setPurchaseDetails(String purchaseDetails) {
		this.purchaseDetails = purchaseDetails;
	}

	public TransactionsEntity getTransactionsEntity() {
		return transactionsEntity;
	}

	public void setTransactionsEntity(TransactionsEntity transactionsEntity) {
		this.transactionsEntity = transactionsEntity;
	}

	@Override
	public String toString() {
		return "PurchasesEntity{" +
			(purchaseTransactionId != 0 ? "purchaseTransactionId=" + purchaseTransactionId + "," : "") +
			(purchaseDetails != null ? " purchaseDetails=" + purchaseDetails + "," : "") +
			(transactionsEntity != null ? " transactionsEntity=" + transactionsEntity + "," : "") +
			"}";
	}

}