package com.farm.entity;

import java.io.Serializable;

public class CompetitionRecordEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int competitionId;

	private int farmId;

	private int rank;

	private FarmEntity farmEntity;

	private FarmCompetitionEntity farmCompetitionEntity;

	public int getCompetitionId() {
		return competitionId;
	}

	public void setCompetitionId(int competitionId) {
		this.competitionId = competitionId;
	}

	public int getFarmId() {
		return farmId;
	}

	public void setFarmId(int farmId) {
		this.farmId = farmId;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public FarmEntity getFarmEntity() {
		return farmEntity;
	}

	public void setFarmEntity(FarmEntity farmEntity) {
		this.farmEntity = farmEntity;
	}

	public FarmCompetitionEntity getFarmCompetitionEntity() {
		return farmCompetitionEntity;
	}

	public void setFarmCompetitionEntity(FarmCompetitionEntity farmCompetitionEntity) {
		this.farmCompetitionEntity = farmCompetitionEntity;
	}

	@Override
	public String toString() {
		return "CompetitionRecordEntity{" +
			(competitionId != 0 ? "competitionId=" + competitionId + "," : "") +
			(farmId != 0 ? "farmId=" + farmId + "," : "") +
			(rank != 0 ? "rank=" + rank + "," : "") +
			(farmEntity != null ? " farmEntity=" + farmEntity + "," : "") +
			(farmCompetitionEntity != null ? " farmCompetitionEntity=" + farmCompetitionEntity + "," : "") +
			"}";
	}

}