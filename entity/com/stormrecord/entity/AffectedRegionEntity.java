package com.stormrecord.entity;

import java.io.Serializable;

public class AffectedRegionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int regionId;

	private int stormId;

	private Double numberCityAffected;

	private StormEntity stormEntity;

	private RegionEntity regionEntity;

	public int getRegionId() {
		return regionId;
	}

	public void setRegionId(int regionId) {
		this.regionId = regionId;
	}

	public int getStormId() {
		return stormId;
	}

	public void setStormId(int stormId) {
		this.stormId = stormId;
	}

	public Double getNumberCityAffected() {
		return numberCityAffected;
	}

	public void setNumberCityAffected(Double numberCityAffected) {
		this.numberCityAffected = numberCityAffected;
	}

	public StormEntity getStormEntity() {
		return stormEntity;
	}

	public void setStormEntity(StormEntity stormEntity) {
		this.stormEntity = stormEntity;
	}

	public RegionEntity getRegionEntity() {
		return regionEntity;
	}

	public void setRegionEntity(RegionEntity regionEntity) {
		this.regionEntity = regionEntity;
	}

	@Override
	public String toString() {
		return "AffectedRegionEntity{" +
			(regionId != 0 ? "regionId=" + regionId + "," : "") +
			(stormId != 0 ? "stormId=" + stormId + "," : "") +
			(numberCityAffected != null ? " numberCityAffected=" + numberCityAffected + "," : "") +
			(stormEntity != null ? " stormEntity=" + stormEntity + "," : "") +
			(regionEntity != null ? " regionEntity=" + regionEntity + "," : "") +
			"}";
	}

}