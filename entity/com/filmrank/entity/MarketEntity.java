package com.filmrank.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class MarketEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int marketId;

	private String country;

	private int numberCities;

	private ArrayList<FilmMarketEstimationEntity> filmMarketEstimationList;

	public int getMarketId() {
		return marketId;
	}

	public void setMarketId(int marketId) {
		this.marketId = marketId;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getNumberCities() {
		return numberCities;
	}

	public void setNumberCities(int numberCities) {
		this.numberCities = numberCities;
	}

	public ArrayList<FilmMarketEstimationEntity> getFilmMarketEstimationList() {
		return filmMarketEstimationList;
	}

	public void setFilmMarketEstimationList(ArrayList<FilmMarketEstimationEntity> filmMarketEstimationList) {
		this.filmMarketEstimationList = filmMarketEstimationList;
	}

	@Override
	public String toString() {
		return "MarketEntity{" +
			(marketId != 0 ? "marketId=" + marketId + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(numberCities != 0 ? "numberCities=" + numberCities + "," : "") +
			(filmMarketEstimationList != null ? " filmMarketEstimationList=" + filmMarketEstimationList + "," : "") +
			"}";
	}

}