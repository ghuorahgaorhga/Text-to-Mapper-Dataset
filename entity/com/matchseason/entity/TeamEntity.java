package com.matchseason.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TeamEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int teamId;

	private String name;

	private ArrayList<MatchSeasonEntity> matchSeasonList;

	private ArrayList<PlayerEntity> playerList;

	public int getTeamId() {
		return teamId;
	}

	public void setTeamId(int teamId) {
		this.teamId = teamId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<MatchSeasonEntity> getMatchSeasonList() {
		return matchSeasonList;
	}

	public void setMatchSeasonList(ArrayList<MatchSeasonEntity> matchSeasonList) {
		this.matchSeasonList = matchSeasonList;
	}

	public ArrayList<PlayerEntity> getPlayerList() {
		return playerList;
	}

	public void setPlayerList(ArrayList<PlayerEntity> playerList) {
		this.playerList = playerList;
	}

	@Override
	public String toString() {
		return "TeamEntity{" +
			(teamId != 0 ? "teamId=" + teamId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(matchSeasonList != null ? " matchSeasonList=" + matchSeasonList + "," : "") +
			(playerList != null ? " playerList=" + playerList + "," : "") +
			"}";
	}

}