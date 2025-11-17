package com.insuranceandeclaims.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PoliciesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int policyId;

	private int customerId;

	private String policyTypeCode;

	private String startDate;

	private String endDate;

	private CustomersEntity customersEntity;

	private ArrayList<ClaimHeadersEntity> claimHeadersList;

	public int getPolicyId() {
		return policyId;
	}

	public void setPolicyId(int policyId) {
		this.policyId = policyId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getPolicyTypeCode() {
		return policyTypeCode;
	}

	public void setPolicyTypeCode(String policyTypeCode) {
		this.policyTypeCode = policyTypeCode;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ArrayList<ClaimHeadersEntity> getClaimHeadersList() {
		return claimHeadersList;
	}

	public void setClaimHeadersList(ArrayList<ClaimHeadersEntity> claimHeadersList) {
		this.claimHeadersList = claimHeadersList;
	}

	@Override
	public String toString() {
		return "PoliciesEntity{" +
			(policyId != 0 ? "policyId=" + policyId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(policyTypeCode != null ? " policyTypeCode=" + policyTypeCode + "," : "") +
			(startDate != null ? " startDate=" + startDate + "," : "") +
			(endDate != null ? " endDate=" + endDate + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(claimHeadersList != null ? " claimHeadersList=" + claimHeadersList + "," : "") +
			"}";
	}

}