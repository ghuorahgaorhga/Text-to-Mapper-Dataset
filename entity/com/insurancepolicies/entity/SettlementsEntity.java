package com.insurancepolicies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SettlementsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int settlementId;

	private int claimId;

	private String dateClaimMade;

	private String dateClaimSettled;

	private int amountClaimed;

	private int amountSettled;

	private int customerPolicyId;

	private ClaimsEntity claimsEntity;

	private ArrayList<PaymentsEntity> paymentsList;

	public int getSettlementId() {
		return settlementId;
	}

	public void setSettlementId(int settlementId) {
		this.settlementId = settlementId;
	}

	public int getClaimId() {
		return claimId;
	}

	public void setClaimId(int claimId) {
		this.claimId = claimId;
	}

	public String getDateClaimMade() {
		return dateClaimMade;
	}

	public void setDateClaimMade(String dateClaimMade) {
		this.dateClaimMade = dateClaimMade;
	}

	public String getDateClaimSettled() {
		return dateClaimSettled;
	}

	public void setDateClaimSettled(String dateClaimSettled) {
		this.dateClaimSettled = dateClaimSettled;
	}

	public int getAmountClaimed() {
		return amountClaimed;
	}

	public void setAmountClaimed(int amountClaimed) {
		this.amountClaimed = amountClaimed;
	}

	public int getAmountSettled() {
		return amountSettled;
	}

	public void setAmountSettled(int amountSettled) {
		this.amountSettled = amountSettled;
	}

	public int getCustomerPolicyId() {
		return customerPolicyId;
	}

	public void setCustomerPolicyId(int customerPolicyId) {
		this.customerPolicyId = customerPolicyId;
	}

	public ClaimsEntity getClaimsEntity() {
		return claimsEntity;
	}

	public void setClaimsEntity(ClaimsEntity claimsEntity) {
		this.claimsEntity = claimsEntity;
	}

	public ArrayList<PaymentsEntity> getPaymentsList() {
		return paymentsList;
	}

	public void setPaymentsList(ArrayList<PaymentsEntity> paymentsList) {
		this.paymentsList = paymentsList;
	}

	@Override
	public String toString() {
		return "SettlementsEntity{" +
			(settlementId != 0 ? "settlementId=" + settlementId + "," : "") +
			(claimId != 0 ? "claimId=" + claimId + "," : "") +
			(dateClaimMade != null ? " dateClaimMade=" + dateClaimMade + "," : "") +
			(dateClaimSettled != null ? " dateClaimSettled=" + dateClaimSettled + "," : "") +
			(amountClaimed != 0 ? "amountClaimed=" + amountClaimed + "," : "") +
			(amountSettled != 0 ? "amountSettled=" + amountSettled + "," : "") +
			(customerPolicyId != 0 ? "customerPolicyId=" + customerPolicyId + "," : "") +
			(claimsEntity != null ? " claimsEntity=" + claimsEntity + "," : "") +
			(paymentsList != null ? " paymentsList=" + paymentsList + "," : "") +
			"}";
	}

}