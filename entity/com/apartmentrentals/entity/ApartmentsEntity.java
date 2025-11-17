package com.apartmentrentals.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ApartmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int aptId;

	private int buildingId;

	private String aptTypeCode;

	private String aptNumber;

	private int bathroomCount;

	private int bedroomCount;

	private String roomCount;

	private ApartmentBuildingsEntity apartmentBuildingsEntity;

	private ApartmentFacilitiesEntity apartmentFacilitiesEntity;

	private ArrayList<ApartmentBookingsEntity> apartmentBookingsList;

	private ArrayList<ViewUnitStatusEntity> viewUnitStatusList;

	public int getAptId() {
		return aptId;
	}

	public void setAptId(int aptId) {
		this.aptId = aptId;
	}

	public int getBuildingId() {
		return buildingId;
	}

	public void setBuildingId(int buildingId) {
		this.buildingId = buildingId;
	}

	public String getAptTypeCode() {
		return aptTypeCode;
	}

	public void setAptTypeCode(String aptTypeCode) {
		this.aptTypeCode = aptTypeCode;
	}

	public String getAptNumber() {
		return aptNumber;
	}

	public void setAptNumber(String aptNumber) {
		this.aptNumber = aptNumber;
	}

	public int getBathroomCount() {
		return bathroomCount;
	}

	public void setBathroomCount(int bathroomCount) {
		this.bathroomCount = bathroomCount;
	}

	public int getBedroomCount() {
		return bedroomCount;
	}

	public void setBedroomCount(int bedroomCount) {
		this.bedroomCount = bedroomCount;
	}

	public String getRoomCount() {
		return roomCount;
	}

	public void setRoomCount(String roomCount) {
		this.roomCount = roomCount;
	}

	public ApartmentBuildingsEntity getApartmentBuildingsEntity() {
		return apartmentBuildingsEntity;
	}

	public void setApartmentBuildingsEntity(ApartmentBuildingsEntity apartmentBuildingsEntity) {
		this.apartmentBuildingsEntity = apartmentBuildingsEntity;
	}

	public ApartmentFacilitiesEntity getApartmentFacilitiesEntity() {
		return apartmentFacilitiesEntity;
	}

	public void setApartmentFacilitiesEntity(ApartmentFacilitiesEntity apartmentFacilitiesEntity) {
		this.apartmentFacilitiesEntity = apartmentFacilitiesEntity;
	}

	public ArrayList<ApartmentBookingsEntity> getApartmentBookingsList() {
		return apartmentBookingsList;
	}

	public void setApartmentBookingsList(ArrayList<ApartmentBookingsEntity> apartmentBookingsList) {
		this.apartmentBookingsList = apartmentBookingsList;
	}

	public ArrayList<ViewUnitStatusEntity> getViewUnitStatusList() {
		return viewUnitStatusList;
	}

	public void setViewUnitStatusList(ArrayList<ViewUnitStatusEntity> viewUnitStatusList) {
		this.viewUnitStatusList = viewUnitStatusList;
	}

	@Override
	public String toString() {
		return "ApartmentsEntity{" +
			(aptId != 0 ? "aptId=" + aptId + "," : "") +
			(buildingId != 0 ? "buildingId=" + buildingId + "," : "") +
			(aptTypeCode != null ? " aptTypeCode=" + aptTypeCode + "," : "") +
			(aptNumber != null ? " aptNumber=" + aptNumber + "," : "") +
			(bathroomCount != 0 ? "bathroomCount=" + bathroomCount + "," : "") +
			(bedroomCount != 0 ? "bedroomCount=" + bedroomCount + "," : "") +
			(roomCount != null ? " roomCount=" + roomCount + "," : "") +
			(apartmentBuildingsEntity != null ? " apartmentBuildingsEntity=" + apartmentBuildingsEntity + "," : "") +
			(apartmentFacilitiesEntity != null ? " apartmentFacilitiesEntity=" + apartmentFacilitiesEntity + "," : "") +
			(apartmentBookingsList != null ? " apartmentBookingsList=" + apartmentBookingsList + "," : "") +
			(viewUnitStatusList != null ? " viewUnitStatusList=" + viewUnitStatusList + "," : "") +
			"}";
	}

}