package com.formula1.entity;

import java.io.Serializable;

public class ConstructorresultsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int constructorResultsId;

	private int raceId;

	private int constructorId;

	private Double points;

	private String status;

	private RacesEntity racesEntity;

	private ConstructorsEntity constructorsEntity;

	public int getConstructorResultsId() {
		return constructorResultsId;
	}

	public void setConstructorResultsId(int constructorResultsId) {
		this.constructorResultsId = constructorResultsId;
	}

	public int getRaceId() {
		return raceId;
	}

	public void setRaceId(int raceId) {
		this.raceId = raceId;
	}

	public int getConstructorId() {
		return constructorId;
	}

	public void setConstructorId(int constructorId) {
		this.constructorId = constructorId;
	}

	public Double getPoints() {
		return points;
	}

	public void setPoints(Double points) {
		this.points = points;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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
		return "ConstructorresultsEntity{" +
			(constructorResultsId != 0 ? "constructorResultsId=" + constructorResultsId + "," : "") +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(constructorId != 0 ? "constructorId=" + constructorId + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(status != null ? " status=" + status + "," : "") +
			(racesEntity != null ? " racesEntity=" + racesEntity + "," : "") +
			(constructorsEntity != null ? " constructorsEntity=" + constructorsEntity + "," : "") +
			"}";
	}

}