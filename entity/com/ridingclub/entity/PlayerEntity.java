package com.ridingclub.entity;

import java.io.Serializable;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private String sponsorName;

	private String playerName;

	private String gender;

	private String residence;

	private String occupation;

	private int votes;

	private String rank;

	private PlayerCoachEntity playerCoachEntity;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public String getSponsorName() {
		return sponsorName;
	}

	public void setSponsorName(String sponsorName) {
		this.sponsorName = sponsorName;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getResidence() {
		return residence;
	}

	public void setResidence(String residence) {
		this.residence = residence;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public int getVotes() {
		return votes;
	}

	public void setVotes(int votes) {
		this.votes = votes;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public PlayerCoachEntity getPlayerCoachEntity() {
		return playerCoachEntity;
	}

	public void setPlayerCoachEntity(PlayerCoachEntity playerCoachEntity) {
		this.playerCoachEntity = playerCoachEntity;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(sponsorName != null ? " sponsorName=" + sponsorName + "," : "") +
			(playerName != null ? " playerName=" + playerName + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(residence != null ? " residence=" + residence + "," : "") +
			(occupation != null ? " occupation=" + occupation + "," : "") +
			(votes != 0 ? "votes=" + votes + "," : "") +
			(rank != null ? " rank=" + rank + "," : "") +
			(playerCoachEntity != null ? " playerCoachEntity=" + playerCoachEntity + "," : "") +
			"}";
	}

}