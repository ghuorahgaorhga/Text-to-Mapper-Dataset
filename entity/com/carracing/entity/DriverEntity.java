package com.carracing.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DriverEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int driverId;

	private String driver;

	private int country;

	private int age;

	private Double car;

	private String make;

	private String points;

	private Double laps;

	private String winnings;

	private CountryEntity countryEntity;

	private ArrayList<TeamEntity> teamList;

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getDriver() {
		return driver;
	}

	public void setDriver(String driver) {
		this.driver = driver;
	}

	public int getCountry() {
		return country;
	}

	public void setCountry(int country) {
		this.country = country;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Double getCar() {
		return car;
	}

	public void setCar(Double car) {
		this.car = car;
	}

	public String getMake() {
		return make;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public String getPoints() {
		return points;
	}

	public void setPoints(String points) {
		this.points = points;
	}

	public Double getLaps() {
		return laps;
	}

	public void setLaps(Double laps) {
		this.laps = laps;
	}

	public String getWinnings() {
		return winnings;
	}

	public void setWinnings(String winnings) {
		this.winnings = winnings;
	}

	public CountryEntity getCountryEntity() {
		return countryEntity;
	}

	public void setCountryEntity(CountryEntity countryEntity) {
		this.countryEntity = countryEntity;
	}

	public ArrayList<TeamEntity> getTeamList() {
		return teamList;
	}

	public void setTeamList(ArrayList<TeamEntity> teamList) {
		this.teamList = teamList;
	}

	@Override
	public String toString() {
		return "DriverEntity{" +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(driver != null ? " driver=" + driver + "," : "") +
			(country != 0 ? "country=" + country + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(car != null ? " car=" + car + "," : "") +
			(make != null ? " make=" + make + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(laps != null ? " laps=" + laps + "," : "") +
			(winnings != null ? " winnings=" + winnings + "," : "") +
			(countryEntity != null ? " countryEntity=" + countryEntity + "," : "") +
			(teamList != null ? " teamList=" + teamList + "," : "") +
			"}";
	}

}