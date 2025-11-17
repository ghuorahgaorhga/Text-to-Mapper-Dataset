package com.baseball1.entity;

import java.io.Serializable;

public class HallOfFameEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String playerId;

	private int yearid;

	private String votedby;

	private Double ballots;

	private Double needed;

	private Double votes;

	private String inducted;

	private String category;

	private String neededNote;

	private PlayerEntity playerEntity;

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public int getYearid() {
		return yearid;
	}

	public void setYearid(int yearid) {
		this.yearid = yearid;
	}

	public String getVotedby() {
		return votedby;
	}

	public void setVotedby(String votedby) {
		this.votedby = votedby;
	}

	public Double getBallots() {
		return ballots;
	}

	public void setBallots(Double ballots) {
		this.ballots = ballots;
	}

	public Double getNeeded() {
		return needed;
	}

	public void setNeeded(Double needed) {
		this.needed = needed;
	}

	public Double getVotes() {
		return votes;
	}

	public void setVotes(Double votes) {
		this.votes = votes;
	}

	public String getInducted() {
		return inducted;
	}

	public void setInducted(String inducted) {
		this.inducted = inducted;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getNeededNote() {
		return neededNote;
	}

	public void setNeededNote(String neededNote) {
		this.neededNote = neededNote;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "HallOfFameEntity{" +
			(playerId != null ? " playerId=" + playerId + "," : "") +
			(yearid != 0 ? "yearid=" + yearid + "," : "") +
			(votedby != null ? " votedby=" + votedby + "," : "") +
			(ballots != null ? " ballots=" + ballots + "," : "") +
			(needed != null ? " needed=" + needed + "," : "") +
			(votes != null ? " votes=" + votes + "," : "") +
			(inducted != null ? " inducted=" + inducted + "," : "") +
			(category != null ? " category=" + category + "," : "") +
			(neededNote != null ? " neededNote=" + neededNote + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}