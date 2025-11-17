package com.sportscompetition.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClubEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clubId;

	private String name;

	private String region;

	private String startYear;

	private ClubRankEntity clubRankEntity;

	private ArrayList<PlayerEntity> playerList;

	private ArrayList<CompetitionResultEntity> competitionResultList;

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getStartYear() {
		return startYear;
	}

	public void setStartYear(String startYear) {
		this.startYear = startYear;
	}

	public ClubRankEntity getClubRankEntity() {
		return clubRankEntity;
	}

	public void setClubRankEntity(ClubRankEntity clubRankEntity) {
		this.clubRankEntity = clubRankEntity;
	}

	public ArrayList<PlayerEntity> getPlayerList() {
		return playerList;
	}

	public void setPlayerList(ArrayList<PlayerEntity> playerList) {
		this.playerList = playerList;
	}

	public ArrayList<CompetitionResultEntity> getCompetitionResultList() {
		return competitionResultList;
	}

	public void setCompetitionResultList(ArrayList<CompetitionResultEntity> competitionResultList) {
		this.competitionResultList = competitionResultList;
	}

	@Override
	public String toString() {
		return "ClubEntity{" +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(region != null ? " region=" + region + "," : "") +
			(startYear != null ? " startYear=" + startYear + "," : "") +
			(clubRankEntity != null ? " clubRankEntity=" + clubRankEntity + "," : "") +
			(playerList != null ? " playerList=" + playerList + "," : "") +
			(competitionResultList != null ? " competitionResultList=" + competitionResultList + "," : "") +
			"}";
	}

}