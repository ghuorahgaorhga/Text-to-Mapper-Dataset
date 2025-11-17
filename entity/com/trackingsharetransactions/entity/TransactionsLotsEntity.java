package com.trackingsharetransactions.entity;

import java.io.Serializable;

public class TransactionsLotsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int transactionId;

	private int lotId;

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getLotId() {
		return lotId;
	}

	public void setLotId(int lotId) {
		this.lotId = lotId;
	}

	@Override
	public String toString() {
		return "TransactionsLotsEntity{" +
			(transactionId != 0 ? "transactionId=" + transactionId + "," : "") +
			(lotId != 0 ? "lotId=" + lotId + "," : "") +
			"}";
	}

}