package com.baseball1.entity;

import java.io.Serializable;

public class ManagerAwardVoteEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String awardId;

	private int year;

	private String leagueId;

	private String playerId;

	private int pointsWon;

	private int pointsMax;

	private int votesFirst;

	public String getAwardId() {
		return awardId;
	}

	public void setAwardId(String awardId) {
		this.awardId = awardId;
	}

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

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public int getPointsWon() {
		return pointsWon;
	}

	public void setPointsWon(int pointsWon) {
		this.pointsWon = pointsWon;
	}

	public int getPointsMax() {
		return pointsMax;
	}

	public void setPointsMax(int pointsMax) {
		this.pointsMax = pointsMax;
	}

	public int getVotesFirst() {
		return votesFirst;
	}

	public void setVotesFirst(int votesFirst) {
		this.votesFirst = votesFirst;
	}

	@Override
	public String toString() {
		return "ManagerAwardVoteEntity{" +
			(awardId != null ? " awardId=" + awardId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(pointsWon != 0 ? "pointsWon=" + pointsWon + "," : "") +
			(pointsMax != 0 ? "pointsMax=" + pointsMax + "," : "") +
			(votesFirst != 0 ? "votesFirst=" + votesFirst + "," : "") +
			"}";
	}

}