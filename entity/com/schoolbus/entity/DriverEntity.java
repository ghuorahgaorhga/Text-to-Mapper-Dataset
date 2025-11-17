package com.schoolbus.entity;

import java.io.Serializable;

public class DriverEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int driverId;

	private String name;

	private String party;

	private String homeCity;

	private int age;

	private SchoolBusEntity schoolBusEntity;

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public String getHomeCity() {
		return homeCity;
	}

	public void setHomeCity(String homeCity) {
		this.homeCity = homeCity;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public SchoolBusEntity getSchoolBusEntity() {
		return schoolBusEntity;
	}

	public void setSchoolBusEntity(SchoolBusEntity schoolBusEntity) {
		this.schoolBusEntity = schoolBusEntity;
	}

	@Override
	public String toString() {
		return "DriverEntity{" +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(party != null ? " party=" + party + "," : "") +
			(homeCity != null ? " homeCity=" + homeCity + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(schoolBusEntity != null ? " schoolBusEntity=" + schoolBusEntity + "," : "") +
			"}";
	}

}