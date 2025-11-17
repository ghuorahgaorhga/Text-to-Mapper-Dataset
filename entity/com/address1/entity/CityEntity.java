package com.address1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String cityCode;

	private String cityName;

	private String state;

	private String country;

	private float latitude;

	private float longitude;

	private ArrayList<StudentEntity> studentList;

	private ArrayList<DirectDistanceEntity> directDistanceList;

	public String getCityCode() {
		return cityCode;
	}

	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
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

	public float getLatitude() {
		return latitude;
	}

	public void setLatitude(float latitude) {
		this.latitude = latitude;
	}

	public float getLongitude() {
		return longitude;
	}

	public void setLongitude(float longitude) {
		this.longitude = longitude;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	public ArrayList<DirectDistanceEntity> getDirectDistanceList() {
		return directDistanceList;
	}

	public void setDirectDistanceList(ArrayList<DirectDistanceEntity> directDistanceList) {
		this.directDistanceList = directDistanceList;
	}

	@Override
	public String toString() {
		return "CityEntity{" +
			(cityCode != null ? " cityCode=" + cityCode + "," : "") +
			(cityName != null ? " cityName=" + cityName + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(latitude != 0.0 ? "latitude=" + latitude + "," : "") +
			(longitude != 0.0 ? "longitude=" + longitude + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			(directDistanceList != null ? " directDistanceList=" + directDistanceList + "," : "") +
			"}";
	}

}