package com.address1.entity;

import java.io.Serializable;

public class DirectDistanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String city1Code;

	private String city2Code;

	private int distance;

	private CityEntity cityEntity;

	public String getCity1Code() {
		return city1Code;
	}

	public void setCity1Code(String city1Code) {
		this.city1Code = city1Code;
	}

	public String getCity2Code() {
		return city2Code;
	}

	public void setCity2Code(String city2Code) {
		this.city2Code = city2Code;
	}

	public int getDistance() {
		return distance;
	}

	public void setDistance(int distance) {
		this.distance = distance;
	}

	public CityEntity getCityEntity() {
		return cityEntity;
	}

	public void setCityEntity(CityEntity cityEntity) {
		this.cityEntity = cityEntity;
	}

	@Override
	public String toString() {
		return "DirectDistanceEntity{" +
			(city1Code != null ? " city1Code=" + city1Code + "," : "") +
			(city2Code != null ? " city2Code=" + city2Code + "," : "") +
			(distance != 0 ? "distance=" + distance + "," : "") +
			(cityEntity != null ? " cityEntity=" + cityEntity + "," : "") +
			"}";
	}

}