package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MaintenanceContractsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int maintenanceContractId;

	private int maintenanceContractCompanyId;

	private String contractStartDate;

	private String contractEndDate;

	private String otherContractDetails;

	private ThirdPartyCompaniesEntity thirdPartyCompaniesEntity;

	private ArrayList<AssetsEntity> assetsList;

	public int getMaintenanceContractId() {
		return maintenanceContractId;
	}

	public void setMaintenanceContractId(int maintenanceContractId) {
		this.maintenanceContractId = maintenanceContractId;
	}

	public int getMaintenanceContractCompanyId() {
		return maintenanceContractCompanyId;
	}

	public void setMaintenanceContractCompanyId(int maintenanceContractCompanyId) {
		this.maintenanceContractCompanyId = maintenanceContractCompanyId;
	}

	public String getContractStartDate() {
		return contractStartDate;
	}

	public void setContractStartDate(String contractStartDate) {
		this.contractStartDate = contractStartDate;
	}

	public String getContractEndDate() {
		return contractEndDate;
	}

	public void setContractEndDate(String contractEndDate) {
		this.contractEndDate = contractEndDate;
	}

	public String getOtherContractDetails() {
		return otherContractDetails;
	}

	public void setOtherContractDetails(String otherContractDetails) {
		this.otherContractDetails = otherContractDetails;
	}

	public ThirdPartyCompaniesEntity getThirdPartyCompaniesEntity() {
		return thirdPartyCompaniesEntity;
	}

	public void setThirdPartyCompaniesEntity(ThirdPartyCompaniesEntity thirdPartyCompaniesEntity) {
		this.thirdPartyCompaniesEntity = thirdPartyCompaniesEntity;
	}

	public ArrayList<AssetsEntity> getAssetsList() {
		return assetsList;
	}

	public void setAssetsList(ArrayList<AssetsEntity> assetsList) {
		this.assetsList = assetsList;
	}

	@Override
	public String toString() {
		return "MaintenanceContractsEntity{" +
			(maintenanceContractId != 0 ? "maintenanceContractId=" + maintenanceContractId + "," : "") +
			(maintenanceContractCompanyId != 0 ? "maintenanceContractCompanyId=" + maintenanceContractCompanyId + "," : "") +
			(contractStartDate != null ? " contractStartDate=" + contractStartDate + "," : "") +
			(contractEndDate != null ? " contractEndDate=" + contractEndDate + "," : "") +
			(otherContractDetails != null ? " otherContractDetails=" + otherContractDetails + "," : "") +
			(thirdPartyCompaniesEntity != null ? " thirdPartyCompaniesEntity=" + thirdPartyCompaniesEntity + "," : "") +
			(assetsList != null ? " assetsList=" + assetsList + "," : "") +
			"}";
	}

}