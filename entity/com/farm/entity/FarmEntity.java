package com.farm.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FarmEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int farmId;

	private int year;

	private Double totalHorses;

	private Double workingHorses;

	private Double totalCattle;

	private Double oxen;

	private Double bulls;

	private Double cows;

	private Double pigs;

	private Double sheepAndGoats;

	private ArrayList<CompetitionRecordEntity> competitionRecordList;

	public int getFarmId() {
		return farmId;
	}

	public void setFarmId(int farmId) {
		this.farmId = farmId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public Double getTotalHorses() {
		return totalHorses;
	}

	public void setTotalHorses(Double totalHorses) {
		this.totalHorses = totalHorses;
	}

	public Double getWorkingHorses() {
		return workingHorses;
	}

	public void setWorkingHorses(Double workingHorses) {
		this.workingHorses = workingHorses;
	}

	public Double getTotalCattle() {
		return totalCattle;
	}

	public void setTotalCattle(Double totalCattle) {
		this.totalCattle = totalCattle;
	}

	public Double getOxen() {
		return oxen;
	}

	public void setOxen(Double oxen) {
		this.oxen = oxen;
	}

	public Double getBulls() {
		return bulls;
	}

	public void setBulls(Double bulls) {
		this.bulls = bulls;
	}

	public Double getCows() {
		return cows;
	}

	public void setCows(Double cows) {
		this.cows = cows;
	}

	public Double getPigs() {
		return pigs;
	}

	public void setPigs(Double pigs) {
		this.pigs = pigs;
	}

	public Double getSheepAndGoats() {
		return sheepAndGoats;
	}

	public void setSheepAndGoats(Double sheepAndGoats) {
		this.sheepAndGoats = sheepAndGoats;
	}

	public ArrayList<CompetitionRecordEntity> getCompetitionRecordList() {
		return competitionRecordList;
	}

	public void setCompetitionRecordList(ArrayList<CompetitionRecordEntity> competitionRecordList) {
		this.competitionRecordList = competitionRecordList;
	}

	@Override
	public String toString() {
		return "FarmEntity{" +
			(farmId != 0 ? "farmId=" + farmId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(totalHorses != null ? " totalHorses=" + totalHorses + "," : "") +
			(workingHorses != null ? " workingHorses=" + workingHorses + "," : "") +
			(totalCattle != null ? " totalCattle=" + totalCattle + "," : "") +
			(oxen != null ? " oxen=" + oxen + "," : "") +
			(bulls != null ? " bulls=" + bulls + "," : "") +
			(cows != null ? " cows=" + cows + "," : "") +
			(pigs != null ? " pigs=" + pigs + "," : "") +
			(sheepAndGoats != null ? " sheepAndGoats=" + sheepAndGoats + "," : "") +
			(competitionRecordList != null ? " competitionRecordList=" + competitionRecordList + "," : "") +
			"}";
	}

}