package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AssetsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int assetId;

	private int maintenanceContractId;

	private int supplierCompanyId;

	private String assetDetails;

	private String assetMake;

	private String assetModel;

	private String assetAcquiredDate;

	private String assetDisposedDate;

	private String otherAssetDetails;

	private ThirdPartyCompaniesEntity thirdPartyCompaniesEntity;

	private MaintenanceContractsEntity maintenanceContractsEntity;

	private ArrayList<PartsEntity> partsList;

	private ArrayList<FaultLogEntity> faultLogList;

	public int getAssetId() {
		return assetId;
	}

	public void setAssetId(int assetId) {
		this.assetId = assetId;
	}

	public int getMaintenanceContractId() {
		return maintenanceContractId;
	}

	public void setMaintenanceContractId(int maintenanceContractId) {
		this.maintenanceContractId = maintenanceContractId;
	}

	public int getSupplierCompanyId() {
		return supplierCompanyId;
	}

	public void setSupplierCompanyId(int supplierCompanyId) {
		this.supplierCompanyId = supplierCompanyId;
	}

	public String getAssetDetails() {
		return assetDetails;
	}

	public void setAssetDetails(String assetDetails) {
		this.assetDetails = assetDetails;
	}

	public String getAssetMake() {
		return assetMake;
	}

	public void setAssetMake(String assetMake) {
		this.assetMake = assetMake;
	}

	public String getAssetModel() {
		return assetModel;
	}

	public void setAssetModel(String assetModel) {
		this.assetModel = assetModel;
	}

	public String getAssetAcquiredDate() {
		return assetAcquiredDate;
	}

	public void setAssetAcquiredDate(String assetAcquiredDate) {
		this.assetAcquiredDate = assetAcquiredDate;
	}

	public String getAssetDisposedDate() {
		return assetDisposedDate;
	}

	public void setAssetDisposedDate(String assetDisposedDate) {
		this.assetDisposedDate = assetDisposedDate;
	}

	public String getOtherAssetDetails() {
		return otherAssetDetails;
	}

	public void setOtherAssetDetails(String otherAssetDetails) {
		this.otherAssetDetails = otherAssetDetails;
	}

	public ThirdPartyCompaniesEntity getThirdPartyCompaniesEntity() {
		return thirdPartyCompaniesEntity;
	}

	public void setThirdPartyCompaniesEntity(ThirdPartyCompaniesEntity thirdPartyCompaniesEntity) {
		this.thirdPartyCompaniesEntity = thirdPartyCompaniesEntity;
	}

	public MaintenanceContractsEntity getMaintenanceContractsEntity() {
		return maintenanceContractsEntity;
	}

	public void setMaintenanceContractsEntity(MaintenanceContractsEntity maintenanceContractsEntity) {
		this.maintenanceContractsEntity = maintenanceContractsEntity;
	}

	public ArrayList<PartsEntity> getPartsList() {
		return partsList;
	}

	public void setPartsList(ArrayList<PartsEntity> partsList) {
		this.partsList = partsList;
	}

	public ArrayList<FaultLogEntity> getFaultLogList() {
		return faultLogList;
	}

	public void setFaultLogList(ArrayList<FaultLogEntity> faultLogList) {
		this.faultLogList = faultLogList;
	}

	@Override
	public String toString() {
		return "AssetsEntity{" +
			(assetId != 0 ? "assetId=" + assetId + "," : "") +
			(maintenanceContractId != 0 ? "maintenanceContractId=" + maintenanceContractId + "," : "") +
			(supplierCompanyId != 0 ? "supplierCompanyId=" + supplierCompanyId + "," : "") +
			(assetDetails != null ? " assetDetails=" + assetDetails + "," : "") +
			(assetMake != null ? " assetMake=" + assetMake + "," : "") +
			(assetModel != null ? " assetModel=" + assetModel + "," : "") +
			(assetAcquiredDate != null ? " assetAcquiredDate=" + assetAcquiredDate + "," : "") +
			(assetDisposedDate != null ? " assetDisposedDate=" + assetDisposedDate + "," : "") +
			(otherAssetDetails != null ? " otherAssetDetails=" + otherAssetDetails + "," : "") +
			(thirdPartyCompaniesEntity != null ? " thirdPartyCompaniesEntity=" + thirdPartyCompaniesEntity + "," : "") +
			(maintenanceContractsEntity != null ? " maintenanceContractsEntity=" + maintenanceContractsEntity + "," : "") +
			(partsList != null ? " partsList=" + partsList + "," : "") +
			(faultLogList != null ? " faultLogList=" + faultLogList + "," : "") +
			"}";
	}

}