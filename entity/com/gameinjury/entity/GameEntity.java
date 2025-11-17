package com.gameinjury.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GameEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int stadiumId;

	private int id;

	private int season;

	private String date;

	private String homeTeam;

	private String awayTeam;

	private String score;

	private String competition;

	private StadiumEntity stadiumEntity;

	private ArrayList<InjuryAccidentEntity> injuryAccidentList;

	public int getStadiumId() {
		return stadiumId;
	}

	public void setStadiumId(int stadiumId) {
		this.stadiumId = stadiumId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getSeason() {
		return season;
	}

	public void setSeason(int season) {
		this.season = season;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getHomeTeam() {
		return homeTeam;
	}

	public void setHomeTeam(String homeTeam) {
		this.homeTeam = homeTeam;
	}

	public String getAwayTeam() {
		return awayTeam;
	}

	public void setAwayTeam(String awayTeam) {
		this.awayTeam = awayTeam;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}

	public String getCompetition() {
		return competition;
	}

	public void setCompetition(String competition) {
		this.competition = competition;
	}

	public StadiumEntity getStadiumEntity() {
		return stadiumEntity;
	}

	public void setStadiumEntity(StadiumEntity stadiumEntity) {
		this.stadiumEntity = stadiumEntity;
	}

	public ArrayList<InjuryAccidentEntity> getInjuryAccidentList() {
		return injuryAccidentList;
	}

	public void setInjuryAccidentList(ArrayList<InjuryAccidentEntity> injuryAccidentList) {
		this.injuryAccidentList = injuryAccidentList;
	}

	@Override
	public String toString() {
		return "GameEntity{" +
			(stadiumId != 0 ? "stadiumId=" + stadiumId + "," : "") +
			(id != 0 ? "id=" + id + "," : "") +
			(season != 0 ? "season=" + season + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(homeTeam != null ? " homeTeam=" + homeTeam + "," : "") +
			(awayTeam != null ? " awayTeam=" + awayTeam + "," : "") +
			(score != null ? " score=" + score + "," : "") +
			(competition != null ? " competition=" + competition + "," : "") +
			(stadiumEntity != null ? " stadiumEntity=" + stadiumEntity + "," : "") +
			(injuryAccidentList != null ? " injuryAccidentList=" + injuryAccidentList + "," : "") +
			"}";
	}

}