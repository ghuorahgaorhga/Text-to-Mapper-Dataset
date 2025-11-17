package com.matchseason.entity;

import java.io.Serializable;

public class MatchSeasonEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double season;

	private String player;

	private String position;

	private int country;

	private int team;

	private int draftPickNumber;

	private String draftClass;

	private String college;

	private TeamEntity teamEntity;

	private CountryEntity countryEntity;

	public Double getSeason() {
		return season;
	}

	public void setSeason(Double season) {
		this.season = season;
	}

	public String getPlayer() {
		return player;
	}

	public void setPlayer(String player) {
		this.player = player;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public int getCountry() {
		return country;
	}

	public void setCountry(int country) {
		this.country = country;
	}

	public int getTeam() {
		return team;
	}

	public void setTeam(int team) {
		this.team = team;
	}

	public int getDraftPickNumber() {
		return draftPickNumber;
	}

	public void setDraftPickNumber(int draftPickNumber) {
		this.draftPickNumber = draftPickNumber;
	}

	public String getDraftClass() {
		return draftClass;
	}

	public void setDraftClass(String draftClass) {
		this.draftClass = draftClass;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}

	public CountryEntity getCountryEntity() {
		return countryEntity;
	}

	public void setCountryEntity(CountryEntity countryEntity) {
		this.countryEntity = countryEntity;
	}

	@Override
	public String toString() {
		return "MatchSeasonEntity{" +
			(season != null ? " season=" + season + "," : "") +
			(player != null ? " player=" + player + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(country != 0 ? "country=" + country + "," : "") +
			(team != 0 ? "team=" + team + "," : "") +
			(draftPickNumber != 0 ? "draftPickNumber=" + draftPickNumber + "," : "") +
			(draftClass != null ? " draftClass=" + draftClass + "," : "") +
			(college != null ? " college=" + college + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			(countryEntity != null ? " countryEntity=" + countryEntity + "," : "") +
			"}";
	}

}