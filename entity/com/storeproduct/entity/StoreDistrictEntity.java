package com.storeproduct.entity;

import java.io.Serializable;

public class StoreDistrictEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int storeId;

	private int districtId;

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public int getDistrictId() {
		return districtId;
	}

	public void setDistrictId(int districtId) {
		this.districtId = districtId;
	}

	@Override
	public String toString() {
		return "StoreDistrictEntity{" +
			(storeId != 0 ? "storeId=" + storeId + "," : "") +
			(districtId != 0 ? "districtId=" + districtId + "," : "") +
			"}";
	}

}