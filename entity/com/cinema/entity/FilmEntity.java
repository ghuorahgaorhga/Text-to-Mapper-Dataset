package com.cinema.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class FilmEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int filmId;

	private int rankInSeries;

	private int numberInSeason;

	private String title;

	private String directedBy;

	private String originalAirDate;

	private String productionCode;

	private ArrayList<ScheduleEntity> scheduleList;

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public int getRankInSeries() {
		return rankInSeries;
	}

	public void setRankInSeries(int rankInSeries) {
		this.rankInSeries = rankInSeries;
	}

	public int getNumberInSeason() {
		return numberInSeason;
	}

	public void setNumberInSeason(int numberInSeason) {
		this.numberInSeason = numberInSeason;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDirectedBy() {
		return directedBy;
	}

	public void setDirectedBy(String directedBy) {
		this.directedBy = directedBy;
	}

	public String getOriginalAirDate() {
		return originalAirDate;
	}

	public void setOriginalAirDate(String originalAirDate) {
		this.originalAirDate = originalAirDate;
	}

	public String getProductionCode() {
		return productionCode;
	}

	public void setProductionCode(String productionCode) {
		this.productionCode = productionCode;
	}

	public ArrayList<ScheduleEntity> getScheduleList() {
		return scheduleList;
	}

	public void setScheduleList(ArrayList<ScheduleEntity> scheduleList) {
		this.scheduleList = scheduleList;
	}

	@Override
	public String toString() {
		return "FilmEntity{" +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(rankInSeries != 0 ? "rankInSeries=" + rankInSeries + "," : "") +
			(numberInSeason != 0 ? "numberInSeason=" + numberInSeason + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(directedBy != null ? " directedBy=" + directedBy + "," : "") +
			(originalAirDate != null ? " originalAirDate=" + originalAirDate + "," : "") +
			(productionCode != null ? " productionCode=" + productionCode + "," : "") +
			(scheduleList != null ? " scheduleList=" + scheduleList + "," : "") +
			"}";
	}

}