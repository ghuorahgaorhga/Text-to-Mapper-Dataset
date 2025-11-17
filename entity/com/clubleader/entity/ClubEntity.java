package com.clubleader.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClubEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clubId;

	private int overallRanking;

	private String teamLeader;

	private String clubName;

	private ArrayList<ClubLeaderEntity> clubLeaderList;

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public int getOverallRanking() {
		return overallRanking;
	}

	public void setOverallRanking(int overallRanking) {
		this.overallRanking = overallRanking;
	}

	public String getTeamLeader() {
		return teamLeader;
	}

	public void setTeamLeader(String teamLeader) {
		this.teamLeader = teamLeader;
	}

	public String getClubName() {
		return clubName;
	}

	public void setClubName(String clubName) {
		this.clubName = clubName;
	}

	public ArrayList<ClubLeaderEntity> getClubLeaderList() {
		return clubLeaderList;
	}

	public void setClubLeaderList(ArrayList<ClubLeaderEntity> clubLeaderList) {
		this.clubLeaderList = clubLeaderList;
	}

	@Override
	public String toString() {
		return "ClubEntity{" +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(overallRanking != 0 ? "overallRanking=" + overallRanking + "," : "") +
			(teamLeader != null ? " teamLeader=" + teamLeader + "," : "") +
			(clubName != null ? " clubName=" + clubName + "," : "") +
			(clubLeaderList != null ? " clubLeaderList=" + clubLeaderList + "," : "") +
			"}";
	}

}