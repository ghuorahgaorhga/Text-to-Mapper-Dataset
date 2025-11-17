package com.videogame.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private int rankOfTheYear;

	private String playerName;

	private String position;

	private String college;

	private ArrayList<GamePlayerEntity> gamePlayerList;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public int getRankOfTheYear() {
		return rankOfTheYear;
	}

	public void setRankOfTheYear(int rankOfTheYear) {
		this.rankOfTheYear = rankOfTheYear;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public ArrayList<GamePlayerEntity> getGamePlayerList() {
		return gamePlayerList;
	}

	public void setGamePlayerList(ArrayList<GamePlayerEntity> gamePlayerList) {
		this.gamePlayerList = gamePlayerList;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(rankOfTheYear != 0 ? "rankOfTheYear=" + rankOfTheYear + "," : "") +
			(playerName != null ? " playerName=" + playerName + "," : "") +
			(position != null ? " position=" + position + "," : "") +
			(college != null ? " college=" + college + "," : "") +
			(gamePlayerList != null ? " gamePlayerList=" + gamePlayerList + "," : "") +
			"}";
	}

}