package com.baseball1.entity;

import java.io.Serializable;

public class PostseasonEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private String round;

	private String teamIdWinner;

	private String leagueIdWinner;

	private String teamIdLoser;

	private String leagueIdLoser;

	private int wins;

	private int losses;

	private int ties;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getRound() {
		return round;
	}

	public void setRound(String round) {
		this.round = round;
	}

	public String getTeamIdWinner() {
		return teamIdWinner;
	}

	public void setTeamIdWinner(String teamIdWinner) {
		this.teamIdWinner = teamIdWinner;
	}

	public String getLeagueIdWinner() {
		return leagueIdWinner;
	}

	public void setLeagueIdWinner(String leagueIdWinner) {
		this.leagueIdWinner = leagueIdWinner;
	}

	public String getTeamIdLoser() {
		return teamIdLoser;
	}

	public void setTeamIdLoser(String teamIdLoser) {
		this.teamIdLoser = teamIdLoser;
	}

	public String getLeagueIdLoser() {
		return leagueIdLoser;
	}

	public void setLeagueIdLoser(String leagueIdLoser) {
		this.leagueIdLoser = leagueIdLoser;
	}

	public int getWins() {
		return wins;
	}

	public void setWins(int wins) {
		this.wins = wins;
	}

	public int getLosses() {
		return losses;
	}

	public void setLosses(int losses) {
		this.losses = losses;
	}

	public int getTies() {
		return ties;
	}

	public void setTies(int ties) {
		this.ties = ties;
	}

	@Override
	public String toString() {
		return "PostseasonEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(round != null ? " round=" + round + "," : "") +
			(teamIdWinner != null ? " teamIdWinner=" + teamIdWinner + "," : "") +
			(leagueIdWinner != null ? " leagueIdWinner=" + leagueIdWinner + "," : "") +
			(teamIdLoser != null ? " teamIdLoser=" + teamIdLoser + "," : "") +
			(leagueIdLoser != null ? " leagueIdLoser=" + leagueIdLoser + "," : "") +
			(wins != 0 ? "wins=" + wins + "," : "") +
			(losses != 0 ? "losses=" + losses + "," : "") +
			(ties != 0 ? "ties=" + ties + "," : "") +
			"}";
	}

}