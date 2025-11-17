package com.insurancefnol.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AvailablePoliciesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int policyId;

	private String policyTypeCode;

	private String customerPhone;

	private ArrayList<CustomersPoliciesEntity> customersPoliciesList;

	public int getPolicyId() {
		return policyId;
	}

	public void setPolicyId(int policyId) {
		this.policyId = policyId;
	}

	public String getPolicyTypeCode() {
		return policyTypeCode;
	}

	public void setPolicyTypeCode(String policyTypeCode) {
		this.policyTypeCode = policyTypeCode;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public ArrayList<CustomersPoliciesEntity> getCustomersPoliciesList() {
		return customersPoliciesList;
	}

	public void setCustomersPoliciesList(ArrayList<CustomersPoliciesEntity> customersPoliciesList) {
		this.customersPoliciesList = customersPoliciesList;
	}

	@Override
	public String toString() {
		return "AvailablePoliciesEntity{" +
			(policyId != 0 ? "policyId=" + policyId + "," : "") +
			(policyTypeCode != null ? " policyTypeCode=" + policyTypeCode + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customersPoliciesList != null ? " customersPoliciesList=" + customersPoliciesList + "," : "") +
			"}";
	}

}