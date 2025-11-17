package com.districtspokesman.entity;

import java.io.Serializable;

public class SpokesmanDistrictEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int spokesmanId;

	private int districtId;

	private String startYear;

	private DistrictEntity districtEntity;

	private SpokesmanEntity spokesmanEntity;

	public int getSpokesmanId() {
		return spokesmanId;
	}

	public void setSpokesmanId(int spokesmanId) {
		this.spokesmanId = spokesmanId;
	}

	public int getDistrictId() {
		return districtId;
	}

	public void setDistrictId(int districtId) {
		this.districtId = districtId;
	}

	public String getStartYear() {
		return startYear;
	}

	public void setStartYear(String startYear) {
		this.startYear = startYear;
	}

	public DistrictEntity getDistrictEntity() {
		return districtEntity;
	}

	public void setDistrictEntity(DistrictEntity districtEntity) {
		this.districtEntity = districtEntity;
	}

	public SpokesmanEntity getSpokesmanEntity() {
		return spokesmanEntity;
	}

	public void setSpokesmanEntity(SpokesmanEntity spokesmanEntity) {
		this.spokesmanEntity = spokesmanEntity;
	}

	@Override
	public String toString() {
		return "SpokesmanDistrictEntity{" +
			(spokesmanId != 0 ? "spokesmanId=" + spokesmanId + "," : "") +
			(districtId != 0 ? "districtId=" + districtId + "," : "") +
			(startYear != null ? " startYear=" + startYear + "," : "") +
			(districtEntity != null ? " districtEntity=" + districtEntity + "," : "") +
			(spokesmanEntity != null ? " spokesmanEntity=" + spokesmanEntity + "," : "") +
			"}";
	}

}