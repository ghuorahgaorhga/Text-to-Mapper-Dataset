package com.wta1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PlayersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int playerId;

	private String firstName;

	private String lastName;

	private String hand;

	private String birthDate;

	private String countryCode;

	private ArrayList<MatchesEntity> matchesList;

	private ArrayList<RankingsEntity> rankingsList;

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getHand() {
		return hand;
	}

	public void setHand(String hand) {
		this.hand = hand;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public ArrayList<MatchesEntity> getMatchesList() {
		return matchesList;
	}

	public void setMatchesList(ArrayList<MatchesEntity> matchesList) {
		this.matchesList = matchesList;
	}

	public ArrayList<RankingsEntity> getRankingsList() {
		return rankingsList;
	}

	public void setRankingsList(ArrayList<RankingsEntity> rankingsList) {
		this.rankingsList = rankingsList;
	}

	@Override
	public String toString() {
		return "PlayersEntity{" +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(hand != null ? " hand=" + hand + "," : "") +
			(birthDate != null ? " birthDate=" + birthDate + "," : "") +
			(countryCode != null ? " countryCode=" + countryCode + "," : "") +
			(matchesList != null ? " matchesList=" + matchesList + "," : "") +
			(rankingsList != null ? " rankingsList=" + rankingsList + "," : "") +
			"}";
	}

}