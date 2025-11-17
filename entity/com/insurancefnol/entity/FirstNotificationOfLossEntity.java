package com.insurancefnol.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FirstNotificationOfLossEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int fNOLId;

	private int customerId;

	private int policyId;

	private int serviceId;

	private CustomersPoliciesEntity customersPoliciesEntity;

	private ServicesEntity servicesEntity;

	private ArrayList<ClaimsEntity> claimsList;

	public int getFNOLId() {
		return fNOLId;
	}

	public void setFNOLId(int fNOLId) {
		this.fNOLId = fNOLId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getPolicyId() {
		return policyId;
	}

	public void setPolicyId(int policyId) {
		this.policyId = policyId;
	}

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public CustomersPoliciesEntity getCustomersPoliciesEntity() {
		return customersPoliciesEntity;
	}

	public void setCustomersPoliciesEntity(CustomersPoliciesEntity customersPoliciesEntity) {
		this.customersPoliciesEntity = customersPoliciesEntity;
	}

	public ServicesEntity getServicesEntity() {
		return servicesEntity;
	}

	public void setServicesEntity(ServicesEntity servicesEntity) {
		this.servicesEntity = servicesEntity;
	}

	public ArrayList<ClaimsEntity> getClaimsList() {
		return claimsList;
	}

	public void setClaimsList(ArrayList<ClaimsEntity> claimsList) {
		this.claimsList = claimsList;
	}

	@Override
	public String toString() {
		return "FirstNotificationOfLossEntity{" +
			(fNOLId != 0 ? "fNOLId=" + fNOLId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(policyId != 0 ? "policyId=" + policyId + "," : "") +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(customersPoliciesEntity != null ? " customersPoliciesEntity=" + customersPoliciesEntity + "," : "") +
			(servicesEntity != null ? " servicesEntity=" + servicesEntity + "," : "") +
			(claimsList != null ? " claimsList=" + claimsList + "," : "") +
			"}";
	}

}