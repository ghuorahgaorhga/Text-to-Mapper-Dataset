package com.pilotrecord.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PilotEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int pilotId;

	private String pilotName;

	private int rank;

	private int age;

	private String nationality;

	private String position;

	private int joinYear;

	private String team;

	private ArrayList<PilotRecordEntity> pilotRecordList;

	public int getPilotId() {
		return pilotId;
	}

	public void setPilotId(int pilotId) {
		this.pilotId = pilotId;
	}

	public String getPilotName() {
		return pilotName;
	}

	public void setPilotName(String pilotName) {
		this.pilotName = pilotName;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public int getJoinYear() {
		return joinYear;
	}

	public void setJoinYear(int joinYear) {
		this.joinYear = joinYear;
	}

	public String getTeam() {
		return team;
	}

	public void setTeam(String team) {
		this.team = team;
	}

	public ArrayList<PilotRecordEntity> getPilotRecordList() {
		return pilotRecordList;
	}

	public void setPilotRecordList(ArrayList<PilotRecordEntity> pilotRecordList) {
		this.pilotRecordList = pilotRecordList;
	}

	@Override
	public String toString() {
		return "PilotEntity{" +
			(pilotId != 0 ? "pilotId=" + pilotId + "," : "") +
			(pilotName != null ? " pilotName=" + pilotName + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(joinYear != 0 ? "joinYear=" + joinYear + "," : "") +
			(team != null ? " team=" + team + "," : "") +
			(pilotRecordList != null ? " pilotRecordList=" + pilotRecordList + "," : "") +
			"}";
	}

}