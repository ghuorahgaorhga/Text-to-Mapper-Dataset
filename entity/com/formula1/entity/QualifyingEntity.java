package com.formula1.entity;

import java.io.Serializable;

public class QualifyingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int qualifyId;

	private int raceId;

	private int driverId;

	private int constructorId;

	private int number;

	private int position;

	private String q1;

	private String q2;

	private String q3;

	private DriversEntity driversEntity;

	private RacesEntity racesEntity;

	private ConstructorsEntity constructorsEntity;

	public int getQualifyId() {
		return qualifyId;
	}

	public void setQualifyId(int qualifyId) {
		this.qualifyId = qualifyId;
	}

	public int getRaceId() {
		return raceId;
	}

	public void setRaceId(int raceId) {
		this.raceId = raceId;
	}

	public int getDriverId() {
		return driverId;
	}

	public void setDriverId(int driverId) {
		this.driverId = driverId;
	}

	public int getConstructorId() {
		return constructorId;
	}

	public void setConstructorId(int constructorId) {
		this.constructorId = constructorId;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public String getQ1() {
		return q1;
	}

	public void setQ1(String q1) {
		this.q1 = q1;
	}

	public String getQ2() {
		return q2;
	}

	public void setQ2(String q2) {
		this.q2 = q2;
	}

	public String getQ3() {
		return q3;
	}

	public void setQ3(String q3) {
		this.q3 = q3;
	}

	public DriversEntity getDriversEntity() {
		return driversEntity;
	}

	public void setDriversEntity(DriversEntity driversEntity) {
		this.driversEntity = driversEntity;
	}

	public RacesEntity getRacesEntity() {
		return racesEntity;
	}

	public void setRacesEntity(RacesEntity racesEntity) {
		this.racesEntity = racesEntity;
	}

	public ConstructorsEntity getConstructorsEntity() {
		return constructorsEntity;
	}

	public void setConstructorsEntity(ConstructorsEntity constructorsEntity) {
		this.constructorsEntity = constructorsEntity;
	}

	@Override
	public String toString() {
		return "QualifyingEntity{" +
			(qualifyId != 0 ? "qualifyId=" + qualifyId + "," : "") +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(driverId != 0 ? "driverId=" + driverId + "," : "") +
			(constructorId != 0 ? "constructorId=" + constructorId + "," : "") +
			(number != 0 ? "number=" + number + "," : "") +
			(position != 0 ? "position=" + position + "," : "") +
			(q1 != null ? " q1=" + q1 + "," : "") +
			(q2 != null ? " q2=" + q2 + "," : "") +
			(q3 != null ? " q3=" + q3 + "," : "") +
			(driversEntity != null ? " driversEntity=" + driversEntity + "," : "") +
			(racesEntity != null ? " racesEntity=" + racesEntity + "," : "") +
			(constructorsEntity != null ? " constructorsEntity=" + constructorsEntity + "," : "") +
			"}";
	}

}