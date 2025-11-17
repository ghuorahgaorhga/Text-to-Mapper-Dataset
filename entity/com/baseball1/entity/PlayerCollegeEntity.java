package com.baseball1.entity;

import java.io.Serializable;

public class PlayerCollegeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private String collegeId;

	private int year;

	private CollegeEntity collegeEntity;

	private PlayerEntity playerEntity;

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public String getCollegeId() {
		return collegeId;
	}

	public void setCollegeId(String collegeId) {
		this.collegeId = collegeId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public CollegeEntity getCollegeEntity() {
		return collegeEntity;
	}

	public void setCollegeEntity(CollegeEntity collegeEntity) {
		this.collegeEntity = collegeEntity;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "PlayerCollegeEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(collegeId != null ? " collegeId=" + collegeId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(collegeEntity != null ? " collegeEntity=" + collegeEntity + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}