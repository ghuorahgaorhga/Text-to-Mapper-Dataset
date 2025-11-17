package com.stormrecord.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RegionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int regionId;

	private String regionCode;

	private String regionName;

	private ArrayList<AffectedRegionEntity> affectedRegionList;

	public int getRegionId() {
		return regionId;
	}

	public void setRegionId(int regionId) {
		this.regionId = regionId;
	}

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public ArrayList<AffectedRegionEntity> getAffectedRegionList() {
		return affectedRegionList;
	}

	public void setAffectedRegionList(ArrayList<AffectedRegionEntity> affectedRegionList) {
		this.affectedRegionList = affectedRegionList;
	}

	@Override
	public String toString() {
		return "RegionEntity{" +
			(regionId != 0 ? "regionId=" + regionId + "," : "") +
			(regionCode != null ? " regionCode=" + regionCode + "," : "") +
			(regionName != null ? " regionName=" + regionName + "," : "") +
			(affectedRegionList != null ? " affectedRegionList=" + affectedRegionList + "," : "") +
			"}";
	}

}