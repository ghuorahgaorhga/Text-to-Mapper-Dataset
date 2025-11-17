package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ThirdPartyCompaniesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int companyId;

	private String companyType;

	private String companyName;

	private String companyAddress;

	private String otherCompanyDetails;

	private ArrayList<MaintenanceContractsEntity> maintenanceContractsList;

	private ArrayList<AssetsEntity> assetsList;

	private ArrayList<MaintenanceEngineersEntity> maintenanceEngineersList;

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public String getCompanyType() {
		return companyType;
	}

	public void setCompanyType(String companyType) {
		this.companyType = companyType;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}

	public String getOtherCompanyDetails() {
		return otherCompanyDetails;
	}

	public void setOtherCompanyDetails(String otherCompanyDetails) {
		this.otherCompanyDetails = otherCompanyDetails;
	}

	public ArrayList<MaintenanceContractsEntity> getMaintenanceContractsList() {
		return maintenanceContractsList;
	}

	public void setMaintenanceContractsList(ArrayList<MaintenanceContractsEntity> maintenanceContractsList) {
		this.maintenanceContractsList = maintenanceContractsList;
	}

	public ArrayList<AssetsEntity> getAssetsList() {
		return assetsList;
	}

	public void setAssetsList(ArrayList<AssetsEntity> assetsList) {
		this.assetsList = assetsList;
	}

	public ArrayList<MaintenanceEngineersEntity> getMaintenanceEngineersList() {
		return maintenanceEngineersList;
	}

	public void setMaintenanceEngineersList(ArrayList<MaintenanceEngineersEntity> maintenanceEngineersList) {
		this.maintenanceEngineersList = maintenanceEngineersList;
	}

	@Override
	public String toString() {
		return "ThirdPartyCompaniesEntity{" +
			(companyId != 0 ? "companyId=" + companyId + "," : "") +
			(companyType != null ? " companyType=" + companyType + "," : "") +
			(companyName != null ? " companyName=" + companyName + "," : "") +
			(companyAddress != null ? " companyAddress=" + companyAddress + "," : "") +
			(otherCompanyDetails != null ? " otherCompanyDetails=" + otherCompanyDetails + "," : "") +
			(maintenanceContractsList != null ? " maintenanceContractsList=" + maintenanceContractsList + "," : "") +
			(assetsList != null ? " assetsList=" + assetsList + "," : "") +
			(maintenanceEngineersList != null ? " maintenanceEngineersList=" + maintenanceEngineersList + "," : "") +
			"}";
	}

}