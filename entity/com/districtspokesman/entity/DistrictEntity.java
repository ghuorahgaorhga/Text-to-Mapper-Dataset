package com.districtspokesman.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DistrictEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int districtId;

	private String name;

	private Double areaKm;

	private Double population;

	private Double densityKm;

	private String governmentWebsite;

	private ArrayList<SpokesmanDistrictEntity> spokesmanDistrictList;

	public int getDistrictId() {
		return districtId;
	}

	public void setDistrictId(int districtId) {
		this.districtId = districtId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getAreaKm() {
		return areaKm;
	}

	public void setAreaKm(Double areaKm) {
		this.areaKm = areaKm;
	}

	public Double getPopulation() {
		return population;
	}

	public void setPopulation(Double population) {
		this.population = population;
	}

	public Double getDensityKm() {
		return densityKm;
	}

	public void setDensityKm(Double densityKm) {
		this.densityKm = densityKm;
	}

	public String getGovernmentWebsite() {
		return governmentWebsite;
	}

	public void setGovernmentWebsite(String governmentWebsite) {
		this.governmentWebsite = governmentWebsite;
	}

	public ArrayList<SpokesmanDistrictEntity> getSpokesmanDistrictList() {
		return spokesmanDistrictList;
	}

	public void setSpokesmanDistrictList(ArrayList<SpokesmanDistrictEntity> spokesmanDistrictList) {
		this.spokesmanDistrictList = spokesmanDistrictList;
	}

	@Override
	public String toString() {
		return "DistrictEntity{" +
			(districtId != 0 ? "districtId=" + districtId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(areaKm != null ? " areaKm=" + areaKm + "," : "") +
			(population != null ? " population=" + population + "," : "") +
			(densityKm != null ? " densityKm=" + densityKm + "," : "") +
			(governmentWebsite != null ? " governmentWebsite=" + governmentWebsite + "," : "") +
			(spokesmanDistrictList != null ? " spokesmanDistrictList=" + spokesmanDistrictList + "," : "") +
			"}";
	}

}