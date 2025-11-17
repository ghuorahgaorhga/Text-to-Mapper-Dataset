package com.aircraft.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PilotEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int pilotId;

	private String name;

	private int age;

	private ArrayList<MatchEntity> matchList;

	public int getPilotId() {
		return pilotId;
	}

	public void setPilotId(int pilotId) {
		this.pilotId = pilotId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<MatchEntity> getMatchList() {
		return matchList;
	}

	public void setMatchList(ArrayList<MatchEntity> matchList) {
		this.matchList = matchList;
	}

	@Override
	public String toString() {
		return "PilotEntity{" +
			(pilotId != 0 ? "pilotId=" + pilotId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(matchList != null ? " matchList=" + matchList + "," : "") +
			"}";
	}

}