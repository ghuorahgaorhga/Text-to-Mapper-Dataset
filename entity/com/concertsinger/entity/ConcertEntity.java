package com.concertsinger.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ConcertEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int concertId;

	private String concertName;

	private String theme;

	private String stadiumId;

	private String year;

	private StadiumEntity stadiumEntity;

	private ArrayList<SingerEntity> singerList;

	public int getConcertId() {
		return concertId;
	}

	public void setConcertId(int concertId) {
		this.concertId = concertId;
	}

	public String getConcertName() {
		return concertName;
	}

	public void setConcertName(String concertName) {
		this.concertName = concertName;
	}

	public String getTheme() {
		return theme;
	}

	public void setTheme(String theme) {
		this.theme = theme;
	}

	public String getStadiumId() {
		return stadiumId;
	}

	public void setStadiumId(String stadiumId) {
		this.stadiumId = stadiumId;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public StadiumEntity getStadiumEntity() {
		return stadiumEntity;
	}

	public void setStadiumEntity(StadiumEntity stadiumEntity) {
		this.stadiumEntity = stadiumEntity;
	}

	public ArrayList<SingerEntity> getSingerList() {
		return singerList;
	}

	public void setSingerList(ArrayList<SingerEntity> singerList) {
		this.singerList = singerList;
	}

	@Override
	public String toString() {
		return "ConcertEntity{" +
			(concertId != 0 ? "concertId=" + concertId + "," : "") +
			(concertName != null ? " concertName=" + concertName + "," : "") +
			(theme != null ? " theme=" + theme + "," : "") +
			(stadiumId != null ? " stadiumId=" + stadiumId + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(stadiumEntity != null ? " stadiumEntity=" + stadiumEntity + "," : "") +
			(singerList != null ? " singerList=" + singerList + "," : "") +
			"}";
	}

}