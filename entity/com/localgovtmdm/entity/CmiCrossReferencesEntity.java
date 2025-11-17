package com.localgovtmdm.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CmiCrossReferencesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int cmiCrossRefId;

	private int masterCustomerId;

	private String sourceSystemCode;

	private CustomerMasterIndexEntity customerMasterIndexEntity;

	private CouncilTaxEntity councilTaxEntity;

	private BusinessRatesEntity businessRatesEntity;

	private BenefitsOverpaymentsEntity benefitsOverpaymentsEntity;

	private ParkingFinesEntity parkingFinesEntity;

	private RentArrearsEntity rentArrearsEntity;

	private ArrayList<ElectoralRegisterEntity> electoralRegisterList;

	public int getCmiCrossRefId() {
		return cmiCrossRefId;
	}

	public void setCmiCrossRefId(int cmiCrossRefId) {
		this.cmiCrossRefId = cmiCrossRefId;
	}

	public int getMasterCustomerId() {
		return masterCustomerId;
	}

	public void setMasterCustomerId(int masterCustomerId) {
		this.masterCustomerId = masterCustomerId;
	}

	public String getSourceSystemCode() {
		return sourceSystemCode;
	}

	public void setSourceSystemCode(String sourceSystemCode) {
		this.sourceSystemCode = sourceSystemCode;
	}

	public CustomerMasterIndexEntity getCustomerMasterIndexEntity() {
		return customerMasterIndexEntity;
	}

	public void setCustomerMasterIndexEntity(CustomerMasterIndexEntity customerMasterIndexEntity) {
		this.customerMasterIndexEntity = customerMasterIndexEntity;
	}

	public CouncilTaxEntity getCouncilTaxEntity() {
		return councilTaxEntity;
	}

	public void setCouncilTaxEntity(CouncilTaxEntity councilTaxEntity) {
		this.councilTaxEntity = councilTaxEntity;
	}

	public BusinessRatesEntity getBusinessRatesEntity() {
		return businessRatesEntity;
	}

	public void setBusinessRatesEntity(BusinessRatesEntity businessRatesEntity) {
		this.businessRatesEntity = businessRatesEntity;
	}

	public BenefitsOverpaymentsEntity getBenefitsOverpaymentsEntity() {
		return benefitsOverpaymentsEntity;
	}

	public void setBenefitsOverpaymentsEntity(BenefitsOverpaymentsEntity benefitsOverpaymentsEntity) {
		this.benefitsOverpaymentsEntity = benefitsOverpaymentsEntity;
	}

	public ParkingFinesEntity getParkingFinesEntity() {
		return parkingFinesEntity;
	}

	public void setParkingFinesEntity(ParkingFinesEntity parkingFinesEntity) {
		this.parkingFinesEntity = parkingFinesEntity;
	}

	public RentArrearsEntity getRentArrearsEntity() {
		return rentArrearsEntity;
	}

	public void setRentArrearsEntity(RentArrearsEntity rentArrearsEntity) {
		this.rentArrearsEntity = rentArrearsEntity;
	}

	public ArrayList<ElectoralRegisterEntity> getElectoralRegisterList() {
		return electoralRegisterList;
	}

	public void setElectoralRegisterList(ArrayList<ElectoralRegisterEntity> electoralRegisterList) {
		this.electoralRegisterList = electoralRegisterList;
	}

	@Override
	public String toString() {
		return "CmiCrossReferencesEntity{" +
			(cmiCrossRefId != 0 ? "cmiCrossRefId=" + cmiCrossRefId + "," : "") +
			(masterCustomerId != 0 ? "masterCustomerId=" + masterCustomerId + "," : "") +
			(sourceSystemCode != null ? " sourceSystemCode=" + sourceSystemCode + "," : "") +
			(customerMasterIndexEntity != null ? " customerMasterIndexEntity=" + customerMasterIndexEntity + "," : "") +
			(councilTaxEntity != null ? " councilTaxEntity=" + councilTaxEntity + "," : "") +
			(businessRatesEntity != null ? " businessRatesEntity=" + businessRatesEntity + "," : "") +
			(benefitsOverpaymentsEntity != null ? " benefitsOverpaymentsEntity=" + benefitsOverpaymentsEntity + "," : "") +
			(parkingFinesEntity != null ? " parkingFinesEntity=" + parkingFinesEntity + "," : "") +
			(rentArrearsEntity != null ? " rentArrearsEntity=" + rentArrearsEntity + "," : "") +
			(electoralRegisterList != null ? " electoralRegisterList=" + electoralRegisterList + "," : "") +
			"}";
	}

}