package com.soccer1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TeamEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private int teamApiId;

	private int teamFifaApiId;

	private String teamLongName;

	private String teamShortName;

	private ArrayList<TeamAttributesEntity> teamAttributesList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getTeamApiId() {
		return teamApiId;
	}

	public void setTeamApiId(int teamApiId) {
		this.teamApiId = teamApiId;
	}

	public int getTeamFifaApiId() {
		return teamFifaApiId;
	}

	public void setTeamFifaApiId(int teamFifaApiId) {
		this.teamFifaApiId = teamFifaApiId;
	}

	public String getTeamLongName() {
		return teamLongName;
	}

	public void setTeamLongName(String teamLongName) {
		this.teamLongName = teamLongName;
	}

	public String getTeamShortName() {
		return teamShortName;
	}

	public void setTeamShortName(String teamShortName) {
		this.teamShortName = teamShortName;
	}

	public ArrayList<TeamAttributesEntity> getTeamAttributesList() {
		return teamAttributesList;
	}

	public void setTeamAttributesList(ArrayList<TeamAttributesEntity> teamAttributesList) {
		this.teamAttributesList = teamAttributesList;
	}

	@Override
	public String toString() {
		return "TeamEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(teamApiId != 0 ? "teamApiId=" + teamApiId + "," : "") +
			(teamFifaApiId != 0 ? "teamFifaApiId=" + teamFifaApiId + "," : "") +
			(teamLongName != null ? " teamLongName=" + teamLongName + "," : "") +
			(teamShortName != null ? " teamShortName=" + teamShortName + "," : "") +
			(teamAttributesList != null ? " teamAttributesList=" + teamAttributesList + "," : "") +
			"}";
	}

}