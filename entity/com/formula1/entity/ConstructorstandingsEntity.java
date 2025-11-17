package com.formula1.entity;

import java.io.Serializable;

public class ConstructorstandingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int constructorStandingsId;

	private int raceId;

	private int constructorId;

	private Double points;

	private int position;

	private String positionText;

	private int wins;

	private RacesEntity racesEntity;

	private ConstructorsEntity constructorsEntity;

	public int getConstructorStandingsId() {
		return constructorStandingsId;
	}

	public void setConstructorStandingsId(int constructorStandingsId) {
		this.constructorStandingsId = constructorStandingsId;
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

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public String getPositionText() {
		return positionText;
	}

	public void setPositionText(String positionText) {
		this.positionText = positionText;
	}

	public int getWins() {
		return wins;
	}

	public void setWins(int wins) {
		this.wins = wins;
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
		return "ConstructorstandingsEntity{" +
			(constructorStandingsId != 0 ? "constructorStandingsId=" + constructorStandingsId + "," : "") +
			(raceId != 0 ? "raceId=" + raceId + "," : "") +
			(constructorId != 0 ? "constructorId=" + constructorId + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(position != 0 ? "position=" + position + "," : "") +
			(positionText != null ? " positionText=" + positionText + "," : "") +
			(wins != 0 ? "wins=" + wins + "," : "") +
			(racesEntity != null ? " racesEntity=" + racesEntity + "," : "") +
			(constructorsEntity != null ? " constructorsEntity=" + constructorsEntity + "," : "") +
			"}";
	}

}