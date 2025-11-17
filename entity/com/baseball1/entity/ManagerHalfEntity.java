package com.baseball1.entity;

import java.io.Serializable;

public class ManagerHalfEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int year;

	private String teamId;

	private String leagueId;

	private int inseason;

	private int half;

	private int g;

	private int w;

	private int l;

	private int rank;

	private TeamEntity teamEntity;

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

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

	public int getInseason() {
		return inseason;
	}

	public void setInseason(int inseason) {
		this.inseason = inseason;
	}

	public int getHalf() {
		return half;
	}

	public void setHalf(int half) {
		this.half = half;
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

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}

	@Override
	public String toString() {
		return "ManagerHalfEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(inseason != 0 ? "inseason=" + inseason + "," : "") +
			(half != 0 ? "half=" + half + "," : "") +
			(g != 0 ? "g=" + g + "," : "") +
			(w != 0 ? "w=" + w + "," : "") +
			(l != 0 ? "l=" + l + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			"}";
	}

}