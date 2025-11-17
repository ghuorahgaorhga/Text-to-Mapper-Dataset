package com.customerscardtransactions.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersCardsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cardId;

	private int customerId;

	private String cardTypeCode;

	private String cardNumber;

	private String dateValidFrom;

	private String dateValidTo;

	private String otherCardDetails;

	private ArrayList<FinancialTransactionsEntity> financialTransactionsList;

	public int getCardId() {
		return cardId;
	}

	public void setCardId(int cardId) {
		this.cardId = cardId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCardTypeCode() {
		return cardTypeCode;
	}

	public void setCardTypeCode(String cardTypeCode) {
		this.cardTypeCode = cardTypeCode;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getDateValidFrom() {
		return dateValidFrom;
	}

	public void setDateValidFrom(String dateValidFrom) {
		this.dateValidFrom = dateValidFrom;
	}

	public String getDateValidTo() {
		return dateValidTo;
	}

	public void setDateValidTo(String dateValidTo) {
		this.dateValidTo = dateValidTo;
	}

	public String getOtherCardDetails() {
		return otherCardDetails;
	}

	public void setOtherCardDetails(String otherCardDetails) {
		this.otherCardDetails = otherCardDetails;
	}

	public ArrayList<FinancialTransactionsEntity> getFinancialTransactionsList() {
		return financialTransactionsList;
	}

	public void setFinancialTransactionsList(ArrayList<FinancialTransactionsEntity> financialTransactionsList) {
		this.financialTransactionsList = financialTransactionsList;
	}

	@Override
	public String toString() {
		return "CustomersCardsEntity{" +
			(cardId != 0 ? "cardId=" + cardId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(cardTypeCode != null ? " cardTypeCode=" + cardTypeCode + "," : "") +
			(cardNumber != null ? " cardNumber=" + cardNumber + "," : "") +
			(dateValidFrom != null ? " dateValidFrom=" + dateValidFrom + "," : "") +
			(dateValidTo != null ? " dateValidTo=" + dateValidTo + "," : "") +
			(otherCardDetails != null ? " otherCardDetails=" + otherCardDetails + "," : "") +
			(financialTransactionsList != null ? " financialTransactionsList=" + financialTransactionsList + "," : "") +
			"}";
	}

}