package com.ridingclub.entity;

import java.io.Serializable;

public class MatchResultEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rank;

	private int clubId;

	private int gold;

	private int bigSilver;

	private int smallSilver;

	private int bronze;

	private int points;

	private ClubEntity clubEntity;

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public int getGold() {
		return gold;
	}

	public void setGold(int gold) {
		this.gold = gold;
	}

	public int getBigSilver() {
		return bigSilver;
	}

	public void setBigSilver(int bigSilver) {
		this.bigSilver = bigSilver;
	}

	public int getSmallSilver() {
		return smallSilver;
	}

	public void setSmallSilver(int smallSilver) {
		this.smallSilver = smallSilver;
	}

	public int getBronze() {
		return bronze;
	}

	public void setBronze(int bronze) {
		this.bronze = bronze;
	}

	public int getPoints() {
		return points;
	}

	public void setPoints(int points) {
		this.points = points;
	}

	public ClubEntity getClubEntity() {
		return clubEntity;
	}

	public void setClubEntity(ClubEntity clubEntity) {
		this.clubEntity = clubEntity;
	}

	@Override
	public String toString() {
		return "MatchResultEntity{" +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(gold != 0 ? "gold=" + gold + "," : "") +
			(bigSilver != 0 ? "bigSilver=" + bigSilver + "," : "") +
			(smallSilver != 0 ? "smallSilver=" + smallSilver + "," : "") +
			(bronze != 0 ? "bronze=" + bronze + "," : "") +
			(points != 0 ? "points=" + points + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			"}";
	}

}