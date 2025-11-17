package com.ridingclub.entity;

import java.io.Serializable;

public class PlayerCoachEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private int coachId;

	private int startingYear;

	private CoachEntity coachEntity;

	private PlayerEntity playerEntity;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public int getCoachId() {
		return coachId;
	}

	public void setCoachId(int coachId) {
		this.coachId = coachId;
	}

	public int getStartingYear() {
		return startingYear;
	}

	public void setStartingYear(int startingYear) {
		this.startingYear = startingYear;
	}

	public CoachEntity getCoachEntity() {
		return coachEntity;
	}

	public void setCoachEntity(CoachEntity coachEntity) {
		this.coachEntity = coachEntity;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "PlayerCoachEntity{" +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(coachId != 0 ? "coachId=" + coachId + "," : "") +
			(startingYear != 0 ? "startingYear=" + startingYear + "," : "") +
			(coachEntity != null ? " coachEntity=" + coachEntity + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}