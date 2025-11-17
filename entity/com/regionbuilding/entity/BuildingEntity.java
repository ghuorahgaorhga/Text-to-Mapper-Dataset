package com.regionbuilding.entity;

import java.io.Serializable;

public class BuildingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int buildingId;

	private int regionId;

	private String name;

	private String address;

	private int numberOfStories;

	private int completedYear;

	private RegionEntity regionEntity;

	public int getBuildingId() {
		return buildingId;
	}

	public void setBuildingId(int buildingId) {
		this.buildingId = buildingId;
	}

	public int getRegionId() {
		return regionId;
	}

	public void setRegionId(int regionId) {
		this.regionId = regionId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getNumberOfStories() {
		return numberOfStories;
	}

	public void setNumberOfStories(int numberOfStories) {
		this.numberOfStories = numberOfStories;
	}

	public int getCompletedYear() {
		return completedYear;
	}

	public void setCompletedYear(int completedYear) {
		this.completedYear = completedYear;
	}

	public RegionEntity getRegionEntity() {
		return regionEntity;
	}

	public void setRegionEntity(RegionEntity regionEntity) {
		this.regionEntity = regionEntity;
	}

	@Override
	public String toString() {
		return "BuildingEntity{" +
			(buildingId != 0 ? "buildingId=" + buildingId + "," : "") +
			(regionId != 0 ? "regionId=" + regionId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(numberOfStories != 0 ? "numberOfStories=" + numberOfStories + "," : "") +
			(completedYear != 0 ? "completedYear=" + completedYear + "," : "") +
			(regionEntity != null ? " regionEntity=" + regionEntity + "," : "") +
			"}";
	}

}