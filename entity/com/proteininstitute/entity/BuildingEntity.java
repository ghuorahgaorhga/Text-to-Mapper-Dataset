package com.proteininstitute.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BuildingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String buildingId;

	private String name;

	private String streetAddress;

	private String yearsAsTallest;

	private int heightFeet;

	private int floors;

	private ArrayList<InstitutionEntity> institutionList;

	public String getBuildingId() {
		return buildingId;
	}

	public void setBuildingId(String buildingId) {
		this.buildingId = buildingId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStreetAddress() {
		return streetAddress;
	}

	public void setStreetAddress(String streetAddress) {
		this.streetAddress = streetAddress;
	}

	public String getYearsAsTallest() {
		return yearsAsTallest;
	}

	public void setYearsAsTallest(String yearsAsTallest) {
		this.yearsAsTallest = yearsAsTallest;
	}

	public int getHeightFeet() {
		return heightFeet;
	}

	public void setHeightFeet(int heightFeet) {
		this.heightFeet = heightFeet;
	}

	public int getFloors() {
		return floors;
	}

	public void setFloors(int floors) {
		this.floors = floors;
	}

	public ArrayList<InstitutionEntity> getInstitutionList() {
		return institutionList;
	}

	public void setInstitutionList(ArrayList<InstitutionEntity> institutionList) {
		this.institutionList = institutionList;
	}

	@Override
	public String toString() {
		return "BuildingEntity{" +
			(buildingId != null ? " buildingId=" + buildingId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(streetAddress != null ? " streetAddress=" + streetAddress + "," : "") +
			(yearsAsTallest != null ? " yearsAsTallest=" + yearsAsTallest + "," : "") +
			(heightFeet != 0 ? "heightFeet=" + heightFeet + "," : "") +
			(floors != 0 ? "floors=" + floors + "," : "") +
			(institutionList != null ? " institutionList=" + institutionList + "," : "") +
			"}";
	}

}