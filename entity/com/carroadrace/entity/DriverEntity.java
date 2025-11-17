package com.carroadrace.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DriverEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int driverId;

	private String driverName;

	private String entrant;

	private String constructor;

	private String chassis;

	private String engine;

	private int age;

	private ArrayList<RaceEntity> raceList;

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public String getDriverName() {
		return driverName;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}

	public String getEntrant() {
		return entrant;
	}

	public void setEntrant(String entrant) {
		this.entrant = entrant;
	}

	public String getConstructor() {
		return constructor;
	}

	public void setConstructor(String constructor) {
		this.constructor = constructor;
	}

	public String getChassis() {
		return chassis;
	}

	public void setChassis(String chassis) {
		this.chassis = chassis;
	}

	public String getEngine() {
		return engine;
	}

	public void setEngine(String engine) {
		this.engine = engine;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<RaceEntity> getRaceList() {
		return raceList;
	}

	public void setRaceList(ArrayList<RaceEntity> raceList) {
		this.raceList = raceList;
	}

	@Override
	public String toString() {
		return "DriverEntity{" +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(driverName != null ? " driverName=" + driverName + "," : "") +
			(entrant != null ? " entrant=" + entrant + "," : "") +
			(constructor != null ? " constructor=" + constructor + "," : "") +
			(chassis != null ? " chassis=" + chassis + "," : "") +
			(engine != null ? " engine=" + engine + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(raceList != null ? " raceList=" + raceList + "," : "") +
			"}";
	}

}