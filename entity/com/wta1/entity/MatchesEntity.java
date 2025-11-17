package com.wta1.entity;

import java.io.Serializable;

public class MatchesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int bestOf;

	private int drawSize;

	private float loserAge;

	private String loserEntry;

	private String loserHand;

	private int loserHt;

	private int loserId;

	private String loserIoc;

	private String loserName;

	private int loserRank;

	private int loserRankPoints;

	private int loserSeed;

	private int matchNum;

	private int minutes;

	private String round;

	private String score;

	private String surface;

	private String tourneyDate;

	private String tourneyId;

	private String tourneyLevel;

	private String tourneyName;

	private float winnerAge;

	private String winnerEntry;

	private String winnerHand;

	private int winnerHt;

	private int winnerId;

	private String winnerIoc;

	private String winnerName;

	private int winnerRank;

	private int winnerRankPoints;

	private int winnerSeed;

	private int year;

	private PlayersEntity playersEntity;

	public int getBestOf() {
		return bestOf;
	}

	public void setBestOf(int bestOf) {
		this.bestOf = bestOf;
	}

	public int getDrawSize() {
		return drawSize;
	}

	public void setDrawSize(int drawSize) {
		this.drawSize = drawSize;
	}

	public float getLoserAge() {
		return loserAge;
	}

	public void setLoserAge(float loserAge) {
		this.loserAge = loserAge;
	}

	public String getLoserEntry() {
		return loserEntry;
	}

	public void setLoserEntry(String loserEntry) {
		this.loserEntry = loserEntry;
	}

	public String getLoserHand() {
		return loserHand;
	}

	public void setLoserHand(String loserHand) {
		this.loserHand = loserHand;
	}

	public int getLoserHt() {
		return loserHt;
	}

	public void setLoserHt(int loserHt) {
		this.loserHt = loserHt;
	}

	public int getLoserId() {
		return loserId;
	}

	public void setLoserId(int loserId) {
		this.loserId = loserId;
	}

	public String getLoserIoc() {
		return loserIoc;
	}

	public void setLoserIoc(String loserIoc) {
		this.loserIoc = loserIoc;
	}

	public String getLoserName() {
		return loserName;
	}

	public void setLoserName(String loserName) {
		this.loserName = loserName;
	}

	public int getLoserRank() {
		return loserRank;
	}

	public void setLoserRank(int loserRank) {
		this.loserRank = loserRank;
	}

	public int getLoserRankPoints() {
		return loserRankPoints;
	}

	public void setLoserRankPoints(int loserRankPoints) {
		this.loserRankPoints = loserRankPoints;
	}

	public int getLoserSeed() {
		return loserSeed;
	}

	public void setLoserSeed(int loserSeed) {
		this.loserSeed = loserSeed;
	}

	public int getMatchNum() {
		return matchNum;
	}

	public void setMatchNum(int matchNum) {
		this.matchNum = matchNum;
	}

	public int getMinutes() {
		return minutes;
	}

	public void setMinutes(int minutes) {
		this.minutes = minutes;
	}

	public String getRound() {
		return round;
	}

	public void setRound(String round) {
		this.round = round;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}

	public String getSurface() {
		return surface;
	}

	public void setSurface(String surface) {
		this.surface = surface;
	}

	public String getTourneyDate() {
		return tourneyDate;
	}

	public void setTourneyDate(String tourneyDate) {
		this.tourneyDate = tourneyDate;
	}

	public String getTourneyId() {
		return tourneyId;
	}

	public void setTourneyId(String tourneyId) {
		this.tourneyId = tourneyId;
	}

	public String getTourneyLevel() {
		return tourneyLevel;
	}

	public void setTourneyLevel(String tourneyLevel) {
		this.tourneyLevel = tourneyLevel;
	}

	public String getTourneyName() {
		return tourneyName;
	}

	public void setTourneyName(String tourneyName) {
		this.tourneyName = tourneyName;
	}

	public float getWinnerAge() {
		return winnerAge;
	}

	public void setWinnerAge(float winnerAge) {
		this.winnerAge = winnerAge;
	}

	public String getWinnerEntry() {
		return winnerEntry;
	}

	public void setWinnerEntry(String winnerEntry) {
		this.winnerEntry = winnerEntry;
	}

	public String getWinnerHand() {
		return winnerHand;
	}

	public void setWinnerHand(String winnerHand) {
		this.winnerHand = winnerHand;
	}

	public int getWinnerHt() {
		return winnerHt;
	}

	public void setWinnerHt(int winnerHt) {
		this.winnerHt = winnerHt;
	}

	public int getWinnerId() {
		return winnerId;
	}

	public void setWinnerId(int winnerId) {
		this.winnerId = winnerId;
	}

	public String getWinnerIoc() {
		return winnerIoc;
	}

	public void setWinnerIoc(String winnerIoc) {
		this.winnerIoc = winnerIoc;
	}

	public String getWinnerName() {
		return winnerName;
	}

	public void setWinnerName(String winnerName) {
		this.winnerName = winnerName;
	}

	public int getWinnerRank() {
		return winnerRank;
	}

	public void setWinnerRank(int winnerRank) {
		this.winnerRank = winnerRank;
	}

	public int getWinnerRankPoints() {
		return winnerRankPoints;
	}

	public void setWinnerRankPoints(int winnerRankPoints) {
		this.winnerRankPoints = winnerRankPoints;
	}

	public int getWinnerSeed() {
		return winnerSeed;
	}

	public void setWinnerSeed(int winnerSeed) {
		this.winnerSeed = winnerSeed;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public PlayersEntity getPlayersEntity() {
		return playersEntity;
	}

	public void setPlayersEntity(PlayersEntity playersEntity) {
		this.playersEntity = playersEntity;
	}

	@Override
	public String toString() {
		return "MatchesEntity{" +
			(bestOf != 0 ? "bestOf=" + bestOf + "," : "") +
			(drawSize != 0 ? "drawSize=" + drawSize + "," : "") +
			(loserAge != 0.0 ? "loserAge=" + loserAge + "," : "") +
			(loserEntry != null ? " loserEntry=" + loserEntry + "," : "") +
			(loserHand != null ? " loserHand=" + loserHand + "," : "") +
			(loserHt != 0 ? "loserHt=" + loserHt + "," : "") +
			(loserId != 0 ? "loserId=" + loserId + "," : "") +
			(loserIoc != null ? " loserIoc=" + loserIoc + "," : "") +
			(loserName != null ? " loserName=" + loserName + "," : "") +
			(loserRank != 0 ? "loserRank=" + loserRank + "," : "") +
			(loserRankPoints != 0 ? "loserRankPoints=" + loserRankPoints + "," : "") +
			(loserSeed != 0 ? "loserSeed=" + loserSeed + "," : "") +
			(matchNum != 0 ? "matchNum=" + matchNum + "," : "") +
			(minutes != 0 ? "minutes=" + minutes + "," : "") +
			(round != null ? " round=" + round + "," : "") +
			(score != null ? " score=" + score + "," : "") +
			(surface != null ? " surface=" + surface + "," : "") +
			(tourneyDate != null ? " tourneyDate=" + tourneyDate + "," : "") +
			(tourneyId != null ? " tourneyId=" + tourneyId + "," : "") +
			(tourneyLevel != null ? " tourneyLevel=" + tourneyLevel + "," : "") +
			(tourneyName != null ? " tourneyName=" + tourneyName + "," : "") +
			(winnerAge != 0.0 ? "winnerAge=" + winnerAge + "," : "") +
			(winnerEntry != null ? " winnerEntry=" + winnerEntry + "," : "") +
			(winnerHand != null ? " winnerHand=" + winnerHand + "," : "") +
			(winnerHt != 0 ? "winnerHt=" + winnerHt + "," : "") +
			(winnerId != 0 ? "winnerId=" + winnerId + "," : "") +
			(winnerIoc != null ? " winnerIoc=" + winnerIoc + "," : "") +
			(winnerName != null ? " winnerName=" + winnerName + "," : "") +
			(winnerRank != 0 ? "winnerRank=" + winnerRank + "," : "") +
			(winnerRankPoints != 0 ? "winnerRankPoints=" + winnerRankPoints + "," : "") +
			(winnerSeed != 0 ? "winnerSeed=" + winnerSeed + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(playersEntity != null ? " playersEntity=" + playersEntity + "," : "") +
			"}";
	}

}