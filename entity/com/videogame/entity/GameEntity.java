package com.videogame.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GameEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int gameId;

	private String title;

	private String releaseDate;

	private String franchise;

	private String developers;

	private int platformId;

	private int unitsSoldMillions;

	private PlatformEntity platformEntity;

	private ArrayList<GamePlayerEntity> gamePlayerList;

	public int getGameId() {
		return gameId;
	}

	public void setGameId(int gameId) {
		this.gameId = gameId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getFranchise() {
		return franchise;
	}

	public void setFranchise(String franchise) {
		this.franchise = franchise;
	}

	public String getDevelopers() {
		return developers;
	}

	public void setDevelopers(String developers) {
		this.developers = developers;
	}

	public int getPlatformId() {
		return platformId;
	}

	public void setPlatformId(int platformId) {
		this.platformId = platformId;
	}

	public int getUnitsSoldMillions() {
		return unitsSoldMillions;
	}

	public void setUnitsSoldMillions(int unitsSoldMillions) {
		this.unitsSoldMillions = unitsSoldMillions;
	}

	public PlatformEntity getPlatformEntity() {
		return platformEntity;
	}

	public void setPlatformEntity(PlatformEntity platformEntity) {
		this.platformEntity = platformEntity;
	}

	public ArrayList<GamePlayerEntity> getGamePlayerList() {
		return gamePlayerList;
	}

	public void setGamePlayerList(ArrayList<GamePlayerEntity> gamePlayerList) {
		this.gamePlayerList = gamePlayerList;
	}

	@Override
	public String toString() {
		return "GameEntity{" +
			(gameId != 0 ? "gameId=" + gameId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(releaseDate != null ? " releaseDate=" + releaseDate + "," : "") +
			(franchise != null ? " franchise=" + franchise + "," : "") +
			(developers != null ? " developers=" + developers + "," : "") +
			(platformId != 0 ? "platformId=" + platformId + "," : "") +
			(unitsSoldMillions != 0 ? "unitsSoldMillions=" + unitsSoldMillions + "," : "") +
			(platformEntity != null ? " platformEntity=" + platformEntity + "," : "") +
			(gamePlayerList != null ? " gamePlayerList=" + gamePlayerList + "," : "") +
			"}";
	}

}