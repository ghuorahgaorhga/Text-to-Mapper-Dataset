package com.videogame.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PlatformEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int platformId;

	private String platformName;

	private String marketDistrict;

	private int downloadRank;

	private ArrayList<GameEntity> gameList;

	public int getPlatformId() {
		return platformId;
	}

	public void setPlatformId(int platformId) {
		this.platformId = platformId;
	}

	public String getPlatformName() {
		return platformName;
	}

	public void setPlatformName(String platformName) {
		this.platformName = platformName;
	}

	public String getMarketDistrict() {
		return marketDistrict;
	}

	public void setMarketDistrict(String marketDistrict) {
		this.marketDistrict = marketDistrict;
	}

	public int getDownloadRank() {
		return downloadRank;
	}

	public void setDownloadRank(int downloadRank) {
		this.downloadRank = downloadRank;
	}

	public ArrayList<GameEntity> getGameList() {
		return gameList;
	}

	public void setGameList(ArrayList<GameEntity> gameList) {
		this.gameList = gameList;
	}

	@Override
	public String toString() {
		return "PlatformEntity{" +
			(platformId != 0 ? "platformId=" + platformId + "," : "") +
			(platformName != null ? " platformName=" + platformName + "," : "") +
			(marketDistrict != null ? " marketDistrict=" + marketDistrict + "," : "") +
			(downloadRank != 0 ? "downloadRank=" + downloadRank + "," : "") +
			(gameList != null ? " gameList=" + gameList + "," : "") +
			"}";
	}

}