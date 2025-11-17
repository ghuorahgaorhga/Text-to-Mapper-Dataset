package com.sportscompetition.entity;

import java.io.Serializable;

public class ClubRankEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double rank;

	private int clubId;

	private Double gold;

	private Double silver;

	private Double bronze;

	private Double total;

	private ClubEntity clubEntity;

	public Double getRank() {
		return rank;
	}

	public void setRank(Double rank) {
		this.rank = rank;
	}

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public Double getGold() {
		return gold;
	}

	public void setGold(Double gold) {
		this.gold = gold;
	}

	public Double getSilver() {
		return silver;
	}

	public void setSilver(Double silver) {
		this.silver = silver;
	}

	public Double getBronze() {
		return bronze;
	}

	public void setBronze(Double bronze) {
		this.bronze = bronze;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public ClubEntity getClubEntity() {
		return clubEntity;
	}

	public void setClubEntity(ClubEntity clubEntity) {
		this.clubEntity = clubEntity;
	}

	@Override
	public String toString() {
		return "ClubRankEntity{" +
			(rank != null ? " rank=" + rank + "," : "") +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(gold != null ? " gold=" + gold + "," : "") +
			(silver != null ? " silver=" + silver + "," : "") +
			(bronze != null ? " bronze=" + bronze + "," : "") +
			(total != null ? " total=" + total + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			"}";
	}

}