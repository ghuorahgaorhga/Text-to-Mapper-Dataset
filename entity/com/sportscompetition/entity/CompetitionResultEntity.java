package com.sportscompetition.entity;

import java.io.Serializable;

public class CompetitionResultEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int competitionId;

	private int clubId1;

	private int clubId2;

	private String score;

	private CompetitionEntity competitionEntity;

	private ClubEntity clubEntity;

	public int getCompetitionId() {
		return competitionId;
	}

	public void setCompetitionId(int competitionId) {
		this.competitionId = competitionId;
	}

	public int getClubId1() {
		return clubId1;
	}

	public void setClubId1(int clubId1) {
		this.clubId1 = clubId1;
	}

	public int getClubId2() {
		return clubId2;
	}

	public void setClubId2(int clubId2) {
		this.clubId2 = clubId2;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}

	public CompetitionEntity getCompetitionEntity() {
		return competitionEntity;
	}

	public void setCompetitionEntity(CompetitionEntity competitionEntity) {
		this.competitionEntity = competitionEntity;
	}

	public ClubEntity getClubEntity() {
		return clubEntity;
	}

	public void setClubEntity(ClubEntity clubEntity) {
		this.clubEntity = clubEntity;
	}

	@Override
	public String toString() {
		return "CompetitionResultEntity{" +
			(competitionId != 0 ? "competitionId=" + competitionId + "," : "") +
			(clubId1 != 0 ? "clubId1=" + clubId1 + "," : "") +
			(clubId2 != 0 ? "clubId2=" + clubId2 + "," : "") +
			(score != null ? " score=" + score + "," : "") +
			(competitionEntity != null ? " competitionEntity=" + competitionEntity + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			"}";
	}

}