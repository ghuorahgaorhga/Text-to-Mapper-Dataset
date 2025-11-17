package com.debate.entity;

import java.io.Serializable;

public class DebatePeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int debateId;

	private int affirmative;

	private int negative;

	private boolean ifAffirmativeWin;

	private PeopleEntity peopleEntity;

	private DebateEntity debateEntity;

	public int getDebateId() {
		return debateId;
	}

	public void setDebateId(int debateId) {
		this.debateId = debateId;
	}

	public int getAffirmative() {
		return affirmative;
	}

	public void setAffirmative(int affirmative) {
		this.affirmative = affirmative;
	}

	public int getNegative() {
		return negative;
	}

	public void setNegative(int negative) {
		this.negative = negative;
	}

	public boolean getIfAffirmativeWin() {
		return ifAffirmativeWin;
	}

	public void setIfAffirmativeWin(boolean ifAffirmativeWin) {
		this.ifAffirmativeWin = ifAffirmativeWin;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	public DebateEntity getDebateEntity() {
		return debateEntity;
	}

	public void setDebateEntity(DebateEntity debateEntity) {
		this.debateEntity = debateEntity;
	}

	@Override
	public String toString() {
		return "DebatePeopleEntity{" +
			(debateId != 0 ? "debateId=" + debateId + "," : "") +
			(affirmative != 0 ? "affirmative=" + affirmative + "," : "") +
			(negative != 0 ? "negative=" + negative + "," : "") +
			(ifAffirmativeWin != false ? "ifAffirmativeWin=" + ifAffirmativeWin + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			(debateEntity != null ? " debateEntity=" + debateEntity + "," : "") +
			"}";
	}

}