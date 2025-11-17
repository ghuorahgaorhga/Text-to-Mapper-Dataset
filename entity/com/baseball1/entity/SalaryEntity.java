package com.baseball1.entity;

import java.io.Serializable;

public class SalaryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String teamId;

	private String leagueId;

	private String playerId;

	private int salary;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getTeamId() {
		return teamId;
	}

	public void setTeamId(String teamId) {
		this.teamId = teamId;
	}

	public String getLeagueId() {
		return leagueId;
	}

	public void setLeagueId(String leagueId) {
		this.leagueId = leagueId;
	}

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "SalaryEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(salary != 0 ? "salary=" + salary + "," : "") +
			"}";
	}

}