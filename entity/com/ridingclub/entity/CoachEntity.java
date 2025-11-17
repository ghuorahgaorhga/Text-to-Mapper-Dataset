package com.ridingclub.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CoachEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int coachId;

	private String coachName;

	private String gender;

	private int clubId;

	private int rank;

	private ClubEntity clubEntity;

	private ArrayList<PlayerCoachEntity> playerCoachList;

	public int getCoachId() {
		return coachId;
	}

	public void setCoachId(int coachId) {
		this.coachId = coachId;
	}

	public String getCoachName() {
		return coachName;
	}

	public void setCoachName(String coachName) {
		this.coachName = coachName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public ClubEntity getClubEntity() {
		return clubEntity;
	}

	public void setClubEntity(ClubEntity clubEntity) {
		this.clubEntity = clubEntity;
	}

	public ArrayList<PlayerCoachEntity> getPlayerCoachList() {
		return playerCoachList;
	}

	public void setPlayerCoachList(ArrayList<PlayerCoachEntity> playerCoachList) {
		this.playerCoachList = playerCoachList;
	}

	@Override
	public String toString() {
		return "CoachEntity{" +
			(coachId != 0 ? "coachId=" + coachId + "," : "") +
			(coachName != null ? " coachName=" + coachName + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			(playerCoachList != null ? " playerCoachList=" + playerCoachList + "," : "") +
			"}";
	}

}