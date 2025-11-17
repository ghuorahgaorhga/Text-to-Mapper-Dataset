package com.trackingsharetransactions.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class InvestorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int investorId;

	private String investorDetails;

	private ArrayList<LotsEntity> lotsList;

	private ArrayList<TransactionsEntity> transactionsList;

	public int getInvestorId() {
		return investorId;
	}

	public void setInvestorId(int investorId) {
		this.investorId = investorId;
	}

	public String getInvestorDetails() {
		return investorDetails;
	}

	public void setInvestorDetails(String investorDetails) {
		this.investorDetails = investorDetails;
	}

	public ArrayList<LotsEntity> getLotsList() {
		return lotsList;
	}

	public void setLotsList(ArrayList<LotsEntity> lotsList) {
		this.lotsList = lotsList;
	}

	public ArrayList<TransactionsEntity> getTransactionsList() {
		return transactionsList;
	}

	public void setTransactionsList(ArrayList<TransactionsEntity> transactionsList) {
		this.transactionsList = transactionsList;
	}

	@Override
	public String toString() {
		return "InvestorsEntity{" +
			(investorId != 0 ? "investorId=" + investorId + "," : "") +
			(investorDetails != null ? " investorDetails=" + investorDetails + "," : "") +
			(lotsList != null ? " lotsList=" + lotsList + "," : "") +
			(transactionsList != null ? " transactionsList=" + transactionsList + "," : "") +
			"}";
	}

}