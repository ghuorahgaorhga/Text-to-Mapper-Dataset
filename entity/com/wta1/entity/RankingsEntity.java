package com.wta1.entity;

import java.io.Serializable;

public class RankingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String rankingDate;

	private int ranking;

	private int playerId;

	private int rankingPoints;

	private int tours;

	private PlayersEntity playersEntity;

	public String getRankingDate() {
		return rankingDate;
	}

	public void setRankingDate(String rankingDate) {
		this.rankingDate = rankingDate;
	}

	public int getRanking() {
		return ranking;
	}

	public void setRanking(int ranking) {
		this.ranking = ranking;
	}

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public int getRankingPoints() {
		return rankingPoints;
	}

	public void setRankingPoints(int rankingPoints) {
		this.rankingPoints = rankingPoints;
	}

	public int getTours() {
		return tours;
	}

	public void setTours(int tours) {
		this.tours = tours;
	}

	public PlayersEntity getPlayersEntity() {
		return playersEntity;
	}

	public void setPlayersEntity(PlayersEntity playersEntity) {
		this.playersEntity = playersEntity;
	}

	@Override
	public String toString() {
		return "RankingsEntity{" +
			(rankingDate != null ? " rankingDate=" + rankingDate + "," : "") +
			(ranking != 0 ? "ranking=" + ranking + "," : "") +
			(playerId != 0 ? "playerId=" + playerId + "," : "") +
			(rankingPoints != 0 ? "rankingPoints=" + rankingPoints + "," : "") +
			(tours != 0 ? "tours=" + tours + "," : "") +
			(playersEntity != null ? " playersEntity=" + playersEntity + "," : "") +
			"}";
	}

}