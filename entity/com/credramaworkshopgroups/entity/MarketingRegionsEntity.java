package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MarketingRegionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String marketingRegionCode;

	private String marketingRegionName;

	private String marketingRegionDescriptrion;

	private String otherDetails;

	private ArrayList<StoresEntity> storesList;

	public String getMarketingRegionCode() {
		return marketingRegionCode;
	}

	public void setMarketingRegionCode(String marketingRegionCode) {
		this.marketingRegionCode = marketingRegionCode;
	}

	public String getMarketingRegionName() {
		return marketingRegionName;
	}

	public void setMarketingRegionName(String marketingRegionName) {
		this.marketingRegionName = marketingRegionName;
	}

	public String getMarketingRegionDescriptrion() {
		return marketingRegionDescriptrion;
	}

	public void setMarketingRegionDescriptrion(String marketingRegionDescriptrion) {
		this.marketingRegionDescriptrion = marketingRegionDescriptrion;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<StoresEntity> getStoresList() {
		return storesList;
	}

	public void setStoresList(ArrayList<StoresEntity> storesList) {
		this.storesList = storesList;
	}

	@Override
	public String toString() {
		return "MarketingRegionsEntity{" +
			(marketingRegionCode != null ? " marketingRegionCode=" + marketingRegionCode + "," : "") +
			(marketingRegionName != null ? " marketingRegionName=" + marketingRegionName + "," : "") +
			(marketingRegionDescriptrion != null ? " marketingRegionDescriptrion=" + marketingRegionDescriptrion + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(storesList != null ? " storesList=" + storesList + "," : "") +
			"}";
	}

}