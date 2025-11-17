package com.assetsmaintenance.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PartsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partId;

	private String partName;

	private String chargeableYn;

	private String chargeableAmount;

	private String otherPartDetails;

	private ArrayList<AssetsEntity> assetsList;

	private ArrayList<PartFaultsEntity> partFaultsList;

	public int getPartId() {
		return partId;
	}

	public void setPartId(int partId) {
		this.partId = partId;
	}

	public String getPartName() {
		return partName;
	}

	public void setPartName(String partName) {
		this.partName = partName;
	}

	public String getChargeableYn() {
		return chargeableYn;
	}

	public void setChargeableYn(String chargeableYn) {
		this.chargeableYn = chargeableYn;
	}

	public String getChargeableAmount() {
		return chargeableAmount;
	}

	public void setChargeableAmount(String chargeableAmount) {
		this.chargeableAmount = chargeableAmount;
	}

	public String getOtherPartDetails() {
		return otherPartDetails;
	}

	public void setOtherPartDetails(String otherPartDetails) {
		this.otherPartDetails = otherPartDetails;
	}

	public ArrayList<AssetsEntity> getAssetsList() {
		return assetsList;
	}

	public void setAssetsList(ArrayList<AssetsEntity> assetsList) {
		this.assetsList = assetsList;
	}

	public ArrayList<PartFaultsEntity> getPartFaultsList() {
		return partFaultsList;
	}

	public void setPartFaultsList(ArrayList<PartFaultsEntity> partFaultsList) {
		this.partFaultsList = partFaultsList;
	}

	@Override
	public String toString() {
		return "PartsEntity{" +
			(partId != 0 ? "partId=" + partId + "," : "") +
			(partName != null ? " partName=" + partName + "," : "") +
			(chargeableYn != null ? " chargeableYn=" + chargeableYn + "," : "") +
			(chargeableAmount != null ? " chargeableAmount=" + chargeableAmount + "," : "") +
			(otherPartDetails != null ? " otherPartDetails=" + otherPartDetails + "," : "") +
			(assetsList != null ? " assetsList=" + assetsList + "," : "") +
			(partFaultsList != null ? " partFaultsList=" + partFaultsList + "," : "") +
			"}";
	}

}