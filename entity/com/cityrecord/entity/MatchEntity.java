package com.cityrecord.entity;

import java.io.Serializable;

public class MatchEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int matchId;

	private String date;

	private String venue;

	private String score;

	private String result;

	private String competition;

	private HostingCityEntity hostingCityEntity;

	public int getMatchId() {
		return matchId;
	}

	public void setMatchId(int matchId) {
		this.matchId = matchId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getCompetition() {
		return competition;
	}

	public void setCompetition(String competition) {
		this.competition = competition;
	}

	public HostingCityEntity getHostingCityEntity() {
		return hostingCityEntity;
	}

	public void setHostingCityEntity(HostingCityEntity hostingCityEntity) {
		this.hostingCityEntity = hostingCityEntity;
	}

	@Override
	public String toString() {
		return "MatchEntity{" +
			(matchId != 0 ? "matchId=" + matchId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(venue != null ? " venue=" + venue + "," : "") +
			(score != null ? " score=" + score + "," : "") +
			(result != null ? " result=" + result + "," : "") +
			(competition != null ? " competition=" + competition + "," : "") +
			(hostingCityEntity != null ? " hostingCityEntity=" + hostingCityEntity + "," : "") +
			"}";
	}

}