package com.soccer3.entity;

import java.io.Serializable;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double playerId;

	private String name;

	private String country;

	private Double earnings;

	private int eventsNumber;

	private int winsCount;

	private int clubId;

	private ClubEntity clubEntity;

	public Double getPlayerId() {
		return playerId;
	}

	public void setPlayerId(Double playerId) {
		this.playerId = playerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Double getEarnings() {
		return earnings;
	}

	public void setEarnings(Double earnings) {
		this.earnings = earnings;
	}

	public int getEventsNumber() {
		return eventsNumber;
	}

	public void setEventsNumber(int eventsNumber) {
		this.eventsNumber = eventsNumber;
	}

	public int getWinsCount() {
		return winsCount;
	}

	public void setWinsCount(int winsCount) {
		this.winsCount = winsCount;
	}

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public ClubEntity getClubEntity() {
		return clubEntity;
	}

	public void setClubEntity(ClubEntity clubEntity) {
		this.clubEntity = clubEntity;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(earnings != null ? " earnings=" + earnings + "," : "") +
			(eventsNumber != 0 ? "eventsNumber=" + eventsNumber + "," : "") +
			(winsCount != 0 ? "winsCount=" + winsCount + "," : "") +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			"}";
	}

}