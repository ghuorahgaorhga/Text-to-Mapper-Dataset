package com.solvencyii.entity;

import java.io.Serializable;

public class AssetsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int assetId;

	private String otherDetails;

	public int getAssetId() {
		return assetId;
	}

	public void setAssetId(int assetId) {
		this.assetId = assetId;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	@Override
	public String toString() {
		return "AssetsEntity{" +
			(assetId != 0 ? "assetId=" + assetId + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			"}";
	}

}