package com.baseball1.entity;

import java.io.Serializable;

public class TeamHalfEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String leagueId;

	private String teamId;

	private int half;

	private String divId;

	private String divWin;

	private int rank;

	private int g;

	private int w;

	private int l;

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

	public int getHalf() {
		return half;
	}

	public void setHalf(int half) {
		this.half = half;
	}

	public String getDivId() {
		return divId;
	}

	public void setDivId(String divId) {
		this.divId = divId;
	}

	public String getDivWin() {
		return divWin;
	}

	public void setDivWin(String divWin) {
		this.divWin = divWin;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getG() {
		return g;
	}

	public void setG(int g) {
		this.g = g;
	}

	public int getW() {
		return w;
	}

	public void setW(int w) {
		this.w = w;
	}

	public int getL() {
		return l;
	}

	public void setL(int l) {
		this.l = l;
	}

	@Override
	public String toString() {
		return "TeamHalfEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(half != 0 ? "half=" + half + "," : "") +
			(divId != null ? " divId=" + divId + "," : "") +
			(divWin != null ? " divWin=" + divWin + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(w != 0 ? "w=" + w + "," : "") +
			(l != 0 ? "l=" + l + "," : "") +
			"}";
	}

}