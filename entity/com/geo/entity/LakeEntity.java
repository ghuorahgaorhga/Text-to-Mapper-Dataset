package com.geo.entity;

import java.io.Serializable;

public class LakeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String lakeName;

	private Double area;

	private String countryName;

	private String stateName;

	public String getLakeName() {
		return lakeName;
	}

	public void setLakeName(String lakeName) {
		this.lakeName = lakeName;
	}

	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	@Override
	public String toString() {
		return "LakeEntity{" +
			(lakeName != null ? " lakeName=" + lakeName + "," : "") +
			(area != null ? " area=" + area + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(stateName != null ? " stateName=" + stateName + "," : "") +
			"}";
	}

}