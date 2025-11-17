package com.themegallery.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ExhibitionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int exhibitionId;

	private int year;

	private String theme;

	private int artistId;

	private Double ticketPrice;

	private ArtistEntity artistEntity;

	private ArrayList<ExhibitionRecordEntity> exhibitionRecordList;

	public int getExhibitionId() {
		return exhibitionId;
	}

	public void setExhibitionId(int exhibitionId) {
		this.exhibitionId = exhibitionId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}

	public int getArtistId() {
		return artistId;
	}

	public void setArtistId(int artistId) {
		this.artistId = artistId;
	}

	public Double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(Double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public ArtistEntity getArtistEntity() {
		return artistEntity;
	}

	public void setArtistEntity(ArtistEntity artistEntity) {
		this.artistEntity = artistEntity;
	}

	public ArrayList<ExhibitionRecordEntity> getExhibitionRecordList() {
		return exhibitionRecordList;
	}

	public void setExhibitionRecordList(ArrayList<ExhibitionRecordEntity> exhibitionRecordList) {
		this.exhibitionRecordList = exhibitionRecordList;
	}

	@Override
	public String toString() {
		return "ExhibitionEntity{" +
			(exhibitionId != 0 ? "exhibitionId=" + exhibitionId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(theme != null ? " theme=" + theme + "," : "") +
			(artistId != 0 ? "artistId=" + artistId + "," : "") +
			(ticketPrice != null ? " ticketPrice=" + ticketPrice + "," : "") +
			(artistEntity != null ? " artistEntity=" + artistEntity + "," : "") +
			(exhibitionRecordList != null ? " exhibitionRecordList=" + exhibitionRecordList + "," : "") +
			"}";
	}

}