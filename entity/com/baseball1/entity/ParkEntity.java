package com.baseball1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ParkEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String parkId;

	private String parkName;

	private String parkAlias;

	private String city;

	private String state;

	private String country;

	private ArrayList<HomeGameEntity> homeGameList;

	public String getParkId() {
		return parkId;
	}

	public void setParkId(String parkId) {
		this.parkId = parkId;
	}

	public String getParkName() {
		return parkName;
	}

	public void setParkName(String parkName) {
		this.parkName = parkName;
	}

	public String getParkAlias() {
		return parkAlias;
	}

	public void setParkAlias(String parkAlias) {
		this.parkAlias = parkAlias;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public ArrayList<HomeGameEntity> getHomeGameList() {
		return homeGameList;
	}

	public void setHomeGameList(ArrayList<HomeGameEntity> homeGameList) {
		this.homeGameList = homeGameList;
	}

	@Override
	public String toString() {
		return "ParkEntity{" +
			(parkId != null ? " parkId=" + parkId + "," : "") +
			(parkName != null ? " parkName=" + parkName + "," : "") +
			(parkAlias != null ? " parkAlias=" + parkAlias + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(homeGameList != null ? " homeGameList=" + homeGameList + "," : "") +
			"}";
	}

}