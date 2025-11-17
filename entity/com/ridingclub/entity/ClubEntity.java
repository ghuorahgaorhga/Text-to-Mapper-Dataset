package com.ridingclub.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClubEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clubId;

	private String clubName;

	private String region;

	private int startYear;

	private ArrayList<CoachEntity> coachList;

	private MatchResultEntity matchResultEntity;

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public String getClubName() {
		return clubName;
	}

	public void setClubName(String clubName) {
		this.clubName = clubName;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public int getStartYear() {
		return startYear;
	}

	public void setStartYear(int startYear) {
		this.startYear = startYear;
	}

	public ArrayList<CoachEntity> getCoachList() {
		return coachList;
	}

	public void setCoachList(ArrayList<CoachEntity> coachList) {
		this.coachList = coachList;
	}

	public MatchResultEntity getMatchResultEntity() {
		return matchResultEntity;
	}

	public void setMatchResultEntity(MatchResultEntity matchResultEntity) {
		this.matchResultEntity = matchResultEntity;
	}

	@Override
	public String toString() {
		return "ClubEntity{" +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(clubName != null ? " clubName=" + clubName + "," : "") +
			(region != null ? " region=" + region + "," : "") +
			(startYear != 0 ? "startYear=" + startYear + "," : "") +
			(coachList != null ? " coachList=" + coachList + "," : "") +
			(matchResultEntity != null ? " matchResultEntity=" + matchResultEntity + "," : "") +
			"}";
	}

}