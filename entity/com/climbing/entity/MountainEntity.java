package com.climbing.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MountainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int mountainId;

	private String name;

	private Double height;

	private Double prominence;

	private String range;

	private String country;

	private ArrayList<ClimberEntity> climberList;

	public int getMountainId() {
		return mountainId;
	}

	public void setMountainId(int mountainId) {
		this.mountainId = mountainId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getProminence() {
		return prominence;
	}

	public void setProminence(Double prominence) {
		this.prominence = prominence;
	}

	public String getRange() {
		return range;
	}

	public void setRange(String range) {
		this.range = range;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public ArrayList<ClimberEntity> getClimberList() {
		return climberList;
	}

	public void setClimberList(ArrayList<ClimberEntity> climberList) {
		this.climberList = climberList;
	}

	@Override
	public String toString() {
		return "MountainEntity{" +
			(mountainId != 0 ? "mountainId=" + mountainId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(prominence != null ? " prominence=" + prominence + "," : "") +
			(range != null ? " range=" + range + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(climberList != null ? " climberList=" + climberList + "," : "") +
			"}";
	}

}