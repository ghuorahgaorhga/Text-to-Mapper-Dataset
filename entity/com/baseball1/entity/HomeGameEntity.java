package com.baseball1.entity;

import java.io.Serializable;

public class HomeGameEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String leagueId;

	private String teamId;

	private String parkId;

	private String spanFirst;

	private String spanLast;

	private int games;

	private int openings;

	private int attendance;

	private ParkEntity parkEntity;

	private TeamEntity teamEntity;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getLeagueId() {
		return leagueId;
	}

	public void setLeagueId(String leagueId) {
		this.leagueId = leagueId;
	}

	public String getTeamId() {
		return teamId;
	}

	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}

	public String getParkId() {
		return parkId;
	}

	public void setParkId(String parkId) {
		this.parkId = parkId;
	}

	public String getSpanFirst() {
		return spanFirst;
	}

	public void setSpanFirst(String spanFirst) {
		this.spanFirst = spanFirst;
	}

	public String getSpanLast() {
		return spanLast;
	}

	public void setSpanLast(String spanLast) {
		this.spanLast = spanLast;
	}

	public int getGames() {
		return games;
	}

	public void setGames(int games) {
		this.games = games;
	}

	public int getOpenings() {
		return openings;
	}

	public void setOpenings(int openings) {
		this.openings = openings;
	}

	public int getAttendance() {
		return attendance;
	}

	public void setAttendance(int attendance) {
		this.attendance = attendance;
	}

	public ParkEntity getParkEntity() {
		return parkEntity;
	}

	public void setParkEntity(ParkEntity parkEntity) {
		this.parkEntity = parkEntity;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}

	@Override
	public String toString() {
		return "HomeGameEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(parkId != null ? " parkId=" + parkId + "," : "") +
			(spanFirst != null ? " spanFirst=" + spanFirst + "," : "") +
			(spanLast != null ? " spanLast=" + spanLast + "," : "") +
			(games != 0 ? "games=" + games + "," : "") +
			(openings != 0 ? "openings=" + openings + "," : "") +
			(attendance != 0 ? "attendance=" + attendance + "," : "") +
			(parkEntity != null ? " parkEntity=" + parkEntity + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			"}";
	}

}