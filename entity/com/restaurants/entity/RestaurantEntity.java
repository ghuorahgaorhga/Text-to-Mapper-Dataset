package com.restaurants.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RestaurantEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String nAME;

	private String fOODType;

	private String cITYName;

	private Double rATING;

	private GeographicEntity geographicEntity;

	private ArrayList<LocationEntity> locationList;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getNAME() {
		return nAME;
	}

	public void setNAME(String nAME) {
		this.nAME = nAME;
	}

	public String getFOODType() {
		return fOODType;
	}

	public void setFOODType(String fOODType) {
		this.fOODType = fOODType;
	}

	public String getCITYName() {
		return cITYName;
	}

	public void setCITYName(String cITYName) {
		this.cITYName = cITYName;
	}

	public Double getRATING() {
		return rATING;
	}

	public void setRATING(Double rATING) {
		this.rATING = rATING;
	}

	public GeographicEntity getGeographicEntity() {
		return geographicEntity;
	}

	public void setGeographicEntity(GeographicEntity geographicEntity) {
		this.geographicEntity = geographicEntity;
	}

	public ArrayList<LocationEntity> getLocationList() {
		return locationList;
	}

	public void setLocationList(ArrayList<LocationEntity> locationList) {
		this.locationList = locationList;
	}

	@Override
	public String toString() {
		return "RestaurantEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(nAME != null ? " nAME=" + nAME + "," : "") +
			(fOODType != null ? " fOODType=" + fOODType + "," : "") +
			(cITYName != null ? " cITYName=" + cITYName + "," : "") +
			(rATING != null ? " rATING=" + rATING + "," : "") +
			(geographicEntity != null ? " geographicEntity=" + geographicEntity + "," : "") +
			(locationList != null ? " locationList=" + locationList + "," : "") +
			"}";
	}

}