package com.game1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class VideoGamesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int gameID;

	private String gName;

	private String gType;

	private ArrayList<PlaysGamesEntity> playsGamesList;

	public int getGameID() {
		return gameID;
	}

	public void setGameID(int gameID) {
		this.gameID = gameID;
	}

	public String getGName() {
		return gName;
	}

	public void setGName(String gName) {
		this.gName = gName;
	}

	public String getGType() {
		return gType;
	}

	public void setGType(String gType) {
		this.gType = gType;
	}

	public ArrayList<PlaysGamesEntity> getPlaysGamesList() {
		return playsGamesList;
	}

	public void setPlaysGamesList(ArrayList<PlaysGamesEntity> playsGamesList) {
		this.playsGamesList = playsGamesList;
	}

	@Override
	public String toString() {
		return "VideoGamesEntity{" +
			(gameID != 0 ? "gameID=" + gameID + "," : "") +
			(gName != null ? " gName=" + gName + "," : "") +
			(gType != null ? " gType=" + gType + "," : "") +
			(playsGamesList != null ? " playsGamesList=" + playsGamesList + "," : "") +
			"}";
	}

}