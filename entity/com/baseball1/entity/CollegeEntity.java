package com.baseball1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CollegeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String collegeId;

	private String nameFull;

	private String city;

	private String state;

	private String country;

	private ArrayList<PlayerCollegeEntity> playerCollegeList;

	public String getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(String collegeId) {
		this.collegeId = collegeId;
	}

	public String getNameFull() {
		return nameFull;
	}

	public void setNameFull(String nameFull) {
		this.nameFull = nameFull;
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

	public ArrayList<PlayerCollegeEntity> getPlayerCollegeList() {
		return playerCollegeList;
	}

	public void setPlayerCollegeList(ArrayList<PlayerCollegeEntity> playerCollegeList) {
		this.playerCollegeList = playerCollegeList;
	}

	@Override
	public String toString() {
		return "CollegeEntity{" +
			(collegeId != null ? " collegeId=" + collegeId + "," : "") +
			(nameFull != null ? " nameFull=" + nameFull + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(playerCollegeList != null ? " playerCollegeList=" + playerCollegeList + "," : "") +
			"}";
	}

}