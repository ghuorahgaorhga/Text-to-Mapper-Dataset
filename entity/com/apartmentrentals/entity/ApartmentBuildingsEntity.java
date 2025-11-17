package com.apartmentrentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ApartmentBuildingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int buildingId;

	private String buildingShortName;

	private String buildingFullName;

	private String buildingDescription;

	private String buildingAddress;

	private String buildingManager;

	private String buildingPhone;

	private ArrayList<ApartmentsEntity> apartmentsList;

	public int getBuildingId() {
		return buildingId;
	}

	public void setBuildingId(int buildingId) {
		this.buildingId = buildingId;
	}

	public String getBuildingShortName() {
		return buildingShortName;
	}

	public void setBuildingShortName(String buildingShortName) {
		this.buildingShortName = buildingShortName;
	}

	public String getBuildingFullName() {
		return buildingFullName;
	}

	public void setBuildingFullName(String buildingFullName) {
		this.buildingFullName = buildingFullName;
	}

	public String getBuildingDescription() {
		return buildingDescription;
	}

	public void setBuildingDescription(String buildingDescription) {
		this.buildingDescription = buildingDescription;
	}

	public String getBuildingAddress() {
		return buildingAddress;
	}

	public void setBuildingAddress(String buildingAddress) {
		this.buildingAddress = buildingAddress;
	}

	public String getBuildingManager() {
		return buildingManager;
	}

	public void setBuildingManager(String buildingManager) {
		this.buildingManager = buildingManager;
	}

	public String getBuildingPhone() {
		return buildingPhone;
	}

	public void setBuildingPhone(String buildingPhone) {
		this.buildingPhone = buildingPhone;
	}

	public ArrayList<ApartmentsEntity> getApartmentsList() {
		return apartmentsList;
	}

	public void setApartmentsList(ArrayList<ApartmentsEntity> apartmentsList) {
		this.apartmentsList = apartmentsList;
	}

	@Override
	public String toString() {
		return "ApartmentBuildingsEntity{" +
			(buildingId != 0 ? "buildingId=" + buildingId + "," : "") +
			(buildingShortName != null ? " buildingShortName=" + buildingShortName + "," : "") +
			(buildingFullName != null ? " buildingFullName=" + buildingFullName + "," : "") +
			(buildingDescription != null ? " buildingDescription=" + buildingDescription + "," : "") +
			(buildingAddress != null ? " buildingAddress=" + buildingAddress + "," : "") +
			(buildingManager != null ? " buildingManager=" + buildingManager + "," : "") +
			(buildingPhone != null ? " buildingPhone=" + buildingPhone + "," : "") +
			(apartmentsList != null ? " apartmentsList=" + apartmentsList + "," : "") +
			"}";
	}

}