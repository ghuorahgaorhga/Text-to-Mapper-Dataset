package com.universitybasketball.entity;

import java.io.Serializable;

public class BasketballMatchEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int teamId;

	private int schoolId;

	private String teamName;

	private String aCCRegularSeason;

	private String aCCPercent;

	private String aCCHome;

	private String aCCRoad;

	private String allGames;

	private int allGamesPercent;

	private String allHome;

	private String allRoad;

	private String allNeutral;

	private UniversityEntity universityEntity;

	public int getTeamId() {
		return teamId;
	}

	public void setTeamId(int teamId) {
		this.teamId = teamId;
	}

	public int getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(int schoolId) {
		this.schoolId = schoolId;
	}

	public String getTeamName() {
		return teamName;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	public String getACCRegularSeason() {
		return aCCRegularSeason;
	}

	public void setACCRegularSeason(String aCCRegularSeason) {
		this.aCCRegularSeason = aCCRegularSeason;
	}

	public String getACCPercent() {
		return aCCPercent;
	}

	public void setACCPercent(String aCCPercent) {
		this.aCCPercent = aCCPercent;
	}

	public String getACCHome() {
		return aCCHome;
	}

	public void setACCHome(String aCCHome) {
		this.aCCHome = aCCHome;
	}

	public String getACCRoad() {
		return aCCRoad;
	}

	public void setACCRoad(String aCCRoad) {
		this.aCCRoad = aCCRoad;
	}

	public String getAllGames() {
		return allGames;
	}

	public void setAllGames(String allGames) {
		this.allGames = allGames;
	}

	public int getAllGamesPercent() {
		return allGamesPercent;
	}

	public void setAllGamesPercent(int allGamesPercent) {
		this.allGamesPercent = allGamesPercent;
	}

	public String getAllHome() {
		return allHome;
	}

	public void setAllHome(String allHome) {
		this.allHome = allHome;
	}

	public String getAllRoad() {
		return allRoad;
	}

	public void setAllRoad(String allRoad) {
		this.allRoad = allRoad;
	}

	public String getAllNeutral() {
		return allNeutral;
	}

	public void setAllNeutral(String allNeutral) {
		this.allNeutral = allNeutral;
	}

	public UniversityEntity getUniversityEntity() {
		return universityEntity;
	}

	public void setUniversityEntity(UniversityEntity universityEntity) {
		this.universityEntity = universityEntity;
	}

	@Override
	public String toString() {
		return "BasketballMatchEntity{" +
			(teamId != 0 ? "teamId=" + teamId + "," : "") +
			(schoolId != 0 ? "schoolId=" + schoolId + "," : "") +
			(teamName != null ? " teamName=" + teamName + "," : "") +
			(aCCRegularSeason != null ? " aCCRegularSeason=" + aCCRegularSeason + "," : "") +
			(aCCPercent != null ? " aCCPercent=" + aCCPercent + "," : "") +
			(aCCHome != null ? " aCCHome=" + aCCHome + "," : "") +
			(aCCRoad != null ? " aCCRoad=" + aCCRoad + "," : "") +
			(allGames != null ? " allGames=" + allGames + "," : "") +
			(allGamesPercent != 0 ? "allGamesPercent=" + allGamesPercent + "," : "") +
			(allHome != null ? " allHome=" + allHome + "," : "") +
			(allRoad != null ? " allRoad=" + allRoad + "," : "") +
			(allNeutral != null ? " allNeutral=" + allNeutral + "," : "") +
			(universityEntity != null ? " universityEntity=" + universityEntity + "," : "") +
			"}";
	}

}