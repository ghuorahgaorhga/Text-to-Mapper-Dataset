package com.baseball1.entity;

import java.io.Serializable;

public class ManagerAwardEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private String awardId;

	private int year;

	private String leagueId;

	private String tie;

	private Double notes;

	private PlayerEntity playerEntity;

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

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

	public String getTie() {
		return tie;
	}

	public void setTie(String tie) {
		this.tie = tie;
	}

	public Double getNotes() {
		return notes;
	}

	public void setNotes(Double notes) {
		this.notes = notes;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "ManagerAwardEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(awardId != null ? " awardId=" + awardId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(leagueId != null ? " leagueId=" + leagueId + "," : "") +
			(tie != null ? " tie=" + tie + "," : "") +
			(notes != null ? " notes=" + notes + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}