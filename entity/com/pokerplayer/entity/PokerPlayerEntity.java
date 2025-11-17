package com.pokerplayer.entity;

import java.io.Serializable;

public class PokerPlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int pokerPlayerId;

	private int peopleId;

	private Double finalTableMade;

	private Double bestFinish;

	private Double moneyRank;

	private Double earnings;

	private PeopleEntity peopleEntity;

	public int getPokerPlayerId() {
		return pokerPlayerId;
	}

	public void setPokerPlayerId(int pokerPlayerId) {
		this.pokerPlayerId = pokerPlayerId;
	}

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public Double getFinalTableMade() {
		return finalTableMade;
	}

	public void setFinalTableMade(Double finalTableMade) {
		this.finalTableMade = finalTableMade;
	}

	public Double getBestFinish() {
		return bestFinish;
	}

	public void setBestFinish(Double bestFinish) {
		this.bestFinish = bestFinish;
	}

	public Double getMoneyRank() {
		return moneyRank;
	}

	public void setMoneyRank(Double moneyRank) {
		this.moneyRank = moneyRank;
	}

	public Double getEarnings() {
		return earnings;
	}

	public void setEarnings(Double earnings) {
		this.earnings = earnings;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	@Override
	public String toString() {
		return "PokerPlayerEntity{" +
			(pokerPlayerId != 0 ? "pokerPlayerId=" + pokerPlayerId + "," : "") +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(finalTableMade != null ? " finalTableMade=" + finalTableMade + "," : "") +
			(bestFinish != null ? " bestFinish=" + bestFinish + "," : "") +
			(moneyRank != null ? " moneyRank=" + moneyRank + "," : "") +
			(earnings != null ? " earnings=" + earnings + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			"}";
	}

}