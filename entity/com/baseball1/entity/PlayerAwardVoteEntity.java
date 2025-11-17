package com.baseball1.entity;

import java.io.Serializable;

public class PlayerAwardVoteEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String awardId;

	private int year;

	private String leagueId;

	private String playerId;

	private Double pointsWon;

	private int pointsMax;

	private Double votesFirst;

	private PlayerEntity playerEntity;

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

	public Double getPointsWon() {
		return pointsWon;
	}

	public void setPointsWon(Double pointsWon) {
		this.pointsWon = pointsWon;
	}

	public int getPointsMax() {
		return pointsMax;
	}

	public void setPointsMax(int pointsMax) {
		this.pointsMax = pointsMax;
	}

	public Double getVotesFirst() {
		return votesFirst;
	}

	public void setVotesFirst(Double votesFirst) {
		this.votesFirst = votesFirst;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "PlayerAwardVoteEntity{" +
			(awardId != null ? " awardId=" + awardId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(pointsWon != null ? " pointsWon=" + pointsWon + "," : "") +
			(pointsMax != 0 ? "pointsMax=" + pointsMax + "," : "") +
			(votesFirst != null ? " votesFirst=" + votesFirst + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}