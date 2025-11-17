package com.insurancepolicies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClaimsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int claimId;

	private int policyId;

	private String dateClaimMade;

	private String dateClaimSettled;

	private int amountClaimed;

	private int amountSettled;

	private CustomerPoliciesEntity customerPoliciesEntity;

	private ArrayList<SettlementsEntity> settlementsList;

	public int getClaimId() {
		return claimId;
	}

	public void setClaimId(int claimId) {
		this.claimId = claimId;
	}

	public int getPolicyId() {
		return policyId;
	}

	public void setPolicyId(int policyId) {
		this.policyId = policyId;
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

	public CustomerPoliciesEntity getCustomerPoliciesEntity() {
		return customerPoliciesEntity;
	}

	public void setCustomerPoliciesEntity(CustomerPoliciesEntity customerPoliciesEntity) {
		this.customerPoliciesEntity = customerPoliciesEntity;
	}

	public ArrayList<SettlementsEntity> getSettlementsList() {
		return settlementsList;
	}

	public void setSettlementsList(ArrayList<SettlementsEntity> settlementsList) {
		this.settlementsList = settlementsList;
	}

	@Override
	public String toString() {
		return "ClaimsEntity{" +
			(claimId != 0 ? "claimId=" + claimId + "," : "") +
			(policyId != 0 ? "policyId=" + policyId + "," : "") +
			(dateClaimMade != null ? " dateClaimMade=" + dateClaimMade + "," : "") +
			(dateClaimSettled != null ? " dateClaimSettled=" + dateClaimSettled + "," : "") +
			(amountClaimed != 0 ? "amountClaimed=" + amountClaimed + "," : "") +
			(amountSettled != 0 ? "amountSettled=" + amountSettled + "," : "") +
			(customerPoliciesEntity != null ? " customerPoliciesEntity=" + customerPoliciesEntity + "," : "") +
			(settlementsList != null ? " settlementsList=" + settlementsList + "," : "") +
			"}";
	}

}