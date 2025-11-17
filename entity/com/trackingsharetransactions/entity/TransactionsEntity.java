package com.trackingsharetransactions.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TransactionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int transactionId;

	private int investorId;

	private String transactionTypeCode;

	private String dateOfTransaction;

	private Double amountOfTransaction;

	private String shareCount;

	private String otherDetails;

	private RefTransactionTypesEntity refTransactionTypesEntity;

	private InvestorsEntity investorsEntity;

	private SalesEntity salesEntity;

	private PurchasesEntity purchasesEntity;

	private ArrayList<LotsEntity> lotsList;

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getInvestorId() {
		return investorId;
	}

	public void setInvestorId(int investorId) {
		this.investorId = investorId;
	}

	public String getTransactionTypeCode() {
		return transactionTypeCode;
	}

	public void setTransactionTypeCode(String transactionTypeCode) {
		this.transactionTypeCode = transactionTypeCode;
	}

	public String getDateOfTransaction() {
		return dateOfTransaction;
	}

	public void setDateOfTransaction(String dateOfTransaction) {
		this.dateOfTransaction = dateOfTransaction;
	}

	public Double getAmountOfTransaction() {
		return amountOfTransaction;
	}

	public void setAmountOfTransaction(Double amountOfTransaction) {
		this.amountOfTransaction = amountOfTransaction;
	}

	public String getShareCount() {
		return shareCount;
	}

	public void setShareCount(String shareCount) {
		this.shareCount = shareCount;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RefTransactionTypesEntity getRefTransactionTypesEntity() {
		return refTransactionTypesEntity;
	}

	public void setRefTransactionTypesEntity(RefTransactionTypesEntity refTransactionTypesEntity) {
		this.refTransactionTypesEntity = refTransactionTypesEntity;
	}

	public InvestorsEntity getInvestorsEntity() {
		return investorsEntity;
	}

	public void setInvestorsEntity(InvestorsEntity investorsEntity) {
		this.investorsEntity = investorsEntity;
	}

	public SalesEntity getSalesEntity() {
		return salesEntity;
	}

	public void setSalesEntity(SalesEntity salesEntity) {
		this.salesEntity = salesEntity;
	}

	public PurchasesEntity getPurchasesEntity() {
		return purchasesEntity;
	}

	public void setPurchasesEntity(PurchasesEntity purchasesEntity) {
		this.purchasesEntity = purchasesEntity;
	}

	public ArrayList<LotsEntity> getLotsList() {
		return lotsList;
	}

	public void setLotsList(ArrayList<LotsEntity> lotsList) {
		this.lotsList = lotsList;
	}

	@Override
	public String toString() {
		return "TransactionsEntity{" +
			(transactionId != 0 ? "transactionId=" + transactionId + "," : "") +
			(investorId != 0 ? "investorId=" + investorId + "," : "") +
			(transactionTypeCode != null ? " transactionTypeCode=" + transactionTypeCode + "," : "") +
			(dateOfTransaction != null ? " dateOfTransaction=" + dateOfTransaction + "," : "") +
			(amountOfTransaction != null ? " amountOfTransaction=" + amountOfTransaction + "," : "") +
			(shareCount != null ? " shareCount=" + shareCount + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refTransactionTypesEntity != null ? " refTransactionTypesEntity=" + refTransactionTypesEntity + "," : "") +
			(investorsEntity != null ? " investorsEntity=" + investorsEntity + "," : "") +
			(salesEntity != null ? " salesEntity=" + salesEntity + "," : "") +
			(purchasesEntity != null ? " purchasesEntity=" + purchasesEntity + "," : "") +
			(lotsList != null ? " lotsList=" + lotsList + "," : "") +
			"}";
	}

}