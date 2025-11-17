package com.matchseason.entity;

import java.io.Serializable;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private String player;

	private String yearsPlayed;

	private String totalWl;

	private String singlesWl;

	private String doublesWl;

	private int team;

	private TeamEntity teamEntity;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public String getPlayer() {
		return player;
	}

	public void setPlayer(String player) {
		this.player = player;
	}

	public String getYearsPlayed() {
		return yearsPlayed;
	}

	public void setYearsPlayed(String yearsPlayed) {
		this.yearsPlayed = yearsPlayed;
	}

	public String getTotalWl() {
		return totalWl;
	}

	public void setTotalWl(String totalWl) {
		this.totalWl = totalWl;
	}

	public String getSinglesWl() {
		return singlesWl;
	}

	public void setSinglesWl(String singlesWl) {
		this.singlesWl = singlesWl;
	}

	public String getDoublesWl() {
		return doublesWl;
	}

	public void setDoublesWl(String doublesWl) {
		this.doublesWl = doublesWl;
	}

	public int getTeam() {
		return team;
	}

	public void setTeam(int team) {
		this.team = team;
	}

	public TeamEntity getTeamEntity() {
		return teamEntity;
	}

	public void setTeamEntity(TeamEntity teamEntity) {
		this.teamEntity = teamEntity;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(player != null ? " player=" + player + "," : "") +
			(yearsPlayed != null ? " yearsPlayed=" + yearsPlayed + "," : "") +
			(totalWl != null ? " totalWl=" + totalWl + "," : "") +
			(singlesWl != null ? " singlesWl=" + singlesWl + "," : "") +
			(doublesWl != null ? " doublesWl=" + doublesWl + "," : "") +
			(team != 0 ? "team=" + team + "," : "") +
			(teamEntity != null ? " teamEntity=" + teamEntity + "," : "") +
			"}";
	}

}