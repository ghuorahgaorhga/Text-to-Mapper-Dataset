package com.baseball1.entity;

import java.io.Serializable;

public class AllStarEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int year;

	private int gameNum;

	private String gameId;

	private String teamId;

	private String leagueId;

	private Double gp;

	private Double startingPos;

	private PlayerEntity playerEntity;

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

	public int getGameNum() {
		return gameNum;
	}

	public void setGameNum(int gameNum) {
		this.gameNum = gameNum;
	}

	public String getGameId() {
		return gameId;
	}

	public void setGameId(String gameId) {
		this.gameId = gameId;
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

	public Double getGp() {
		return gp;
	}

	public void setGp(Double gp) {
		this.gp = gp;
	}

	public Double getStartingPos() {
		return startingPos;
	}

	public void setStartingPos(Double startingPos) {
		this.startingPos = startingPos;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "AllStarEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(gameNum != 0 ? "gameNum=" + gameNum + "," : "") +
			(gameId != null ? " gameId=" + gameId + "," : "") +
			(teamId != null ? " teamId=" + teamId + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(gp != null ? " gp=" + gp + "," : "") +
			(startingPos != null ? " startingPos=" + startingPos + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}