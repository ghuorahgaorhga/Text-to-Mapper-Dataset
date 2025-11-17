package com.trackingsharetransactions.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class LotsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int lotId;

	private int investorId;

	private String lotDetails;

	private InvestorsEntity investorsEntity;

	private ArrayList<TransactionsEntity> transactionsList;

	public int getLotId() {
		return lotId;
	}

	public void setLotId(int lotId) {
		this.lotId = lotId;
	}

	public int getInvestorId() {
		return investorId;
	}

	public void setInvestorId(int investorId) {
		this.investorId = investorId;
	}

	public String getLotDetails() {
		return lotDetails;
	}

	public void setLotDetails(String lotDetails) {
		this.lotDetails = lotDetails;
	}

	public InvestorsEntity getInvestorsEntity() {
		return investorsEntity;
	}

	public void setInvestorsEntity(InvestorsEntity investorsEntity) {
		this.investorsEntity = investorsEntity;
	}

	public ArrayList<TransactionsEntity> getTransactionsList() {
		return transactionsList;
	}

	public void setTransactionsList(ArrayList<TransactionsEntity> transactionsList) {
		this.transactionsList = transactionsList;
	}

	@Override
	public String toString() {
		return "LotsEntity{" +
			(lotId != 0 ? "lotId=" + lotId + "," : "") +
			(investorId != 0 ? "investorId=" + investorId + "," : "") +
			(lotDetails != null ? " lotDetails=" + lotDetails + "," : "") +
			(investorsEntity != null ? " investorsEntity=" + investorsEntity + "," : "") +
			(transactionsList != null ? " transactionsList=" + transactionsList + "," : "") +
			"}";
	}

}