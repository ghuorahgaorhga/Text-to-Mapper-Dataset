package com.filmrank.entity;

import java.io.Serializable;

public class FilmMarketEstimationEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int estimationId;

	private Double lowEstimate;

	private Double highEstimate;

	private int filmId;

	private String type;

	private int marketId;

	private int year;

	private MarketEntity marketEntity;

	private FilmEntity filmEntity;

	public int getEstimationId() {
		return estimationId;
	}

	public void setEstimationId(int estimationId) {
		this.estimationId = estimationId;
	}

	public Double getLowEstimate() {
		return lowEstimate;
	}

	public void setLowEstimate(Double lowEstimate) {
		this.lowEstimate = lowEstimate;
	}

	public Double getHighEstimate() {
		return highEstimate;
	}

	public void setHighEstimate(Double highEstimate) {
		this.highEstimate = highEstimate;
	}

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getMarketId() {
		return marketId;
	}

	public void setMarketId(int marketId) {
		this.marketId = marketId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public MarketEntity getMarketEntity() {
		return marketEntity;
	}

	public void setMarketEntity(MarketEntity marketEntity) {
		this.marketEntity = marketEntity;
	}

	public FilmEntity getFilmEntity() {
		return filmEntity;
	}

	public void setFilmEntity(FilmEntity filmEntity) {
		this.filmEntity = filmEntity;
	}

	@Override
	public String toString() {
		return "FilmMarketEstimationEntity{" +
			(estimationId != 0 ? "estimationId=" + estimationId + "," : "") +
			(lowEstimate != null ? " lowEstimate=" + lowEstimate + "," : "") +
			(highEstimate != null ? " highEstimate=" + highEstimate + "," : "") +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(type != null ? " type=" + type + "," : "") +
			(marketId != 0 ? "marketId=" + marketId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(marketEntity != null ? " marketEntity=" + marketEntity + "," : "") +
			(filmEntity != null ? " filmEntity=" + filmEntity + "," : "") +
			"}";
	}

}