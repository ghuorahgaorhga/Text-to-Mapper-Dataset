package com.universityrank.entity;

import java.io.Serializable;

public class OverallRankingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int rank;

	private int universityId;

	private int reputationPoint;

	private int researchPoint;

	private int citationPoint;

	private int total;

	private UniversityEntity universityEntity;

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getUniversityId() {
		return universityId;
	}

	public void setUniversityId(int universityId) {
		this.universityId = universityId;
	}

	public int getReputationPoint() {
		return reputationPoint;
	}

	public void setReputationPoint(int reputationPoint) {
		this.reputationPoint = reputationPoint;
	}

	public int getResearchPoint() {
		return researchPoint;
	}

	public void setResearchPoint(int researchPoint) {
		this.researchPoint = researchPoint;
	}

	public int getCitationPoint() {
		return citationPoint;
	}

	public void setCitationPoint(int citationPoint) {
		this.citationPoint = citationPoint;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	public UniversityEntity getUniversityEntity() {
		return universityEntity;
	}

	public void setUniversityEntity(UniversityEntity universityEntity) {
		this.universityEntity = universityEntity;
	}

	@Override
	public String toString() {
		return "OverallRankingEntity{" +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(universityId != 0 ? "universityId=" + universityId + "," : "") +
			(reputationPoint != 0 ? "reputationPoint=" + reputationPoint + "," : "") +
			(researchPoint != 0 ? "researchPoint=" + researchPoint + "," : "") +
			(citationPoint != 0 ? "citationPoint=" + citationPoint + "," : "") +
			(total != 0 ? "total=" + total + "," : "") +
			(universityEntity != null ? " universityEntity=" + universityEntity + "," : "") +
			"}";
	}

}