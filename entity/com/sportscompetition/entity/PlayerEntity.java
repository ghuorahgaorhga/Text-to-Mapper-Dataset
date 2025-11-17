package com.sportscompetition.entity;

import java.io.Serializable;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private String name;

	private String position;

	private int clubId;

	private Double apps;

	private Double tries;

	private String goals;

	private Double points;

	private ClubEntity clubEntity;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public int getClubId() {
		return clubId;
	}

	public void setClubId(int clubId) {
		this.clubId = clubId;
	}

	public Double getApps() {
		return apps;
	}

	public void setApps(Double apps) {
		this.apps = apps;
	}

	public Double getTries() {
		return tries;
	}

	public void setTries(Double tries) {
		this.tries = tries;
	}

	public String getGoals() {
		return goals;
	}

	public void setGoals(String goals) {
		this.goals = goals;
	}

	public Double getPoints() {
		return points;
	}

	public void setPoints(Double points) {
		this.points = points;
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
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(clubId != 0 ? "clubId=" + clubId + "," : "") +
			(apps != null ? " apps=" + apps + "," : "") +
			(tries != null ? " tries=" + tries + "," : "") +
			(goals != null ? " goals=" + goals + "," : "") +
			(points != null ? " points=" + points + "," : "") +
			(clubEntity != null ? " clubEntity=" + clubEntity + "," : "") +
			"}";
	}

}