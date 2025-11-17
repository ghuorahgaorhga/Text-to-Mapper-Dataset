package com.voter1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ContestantsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int contestantNumber;

	private String contestantName;

	private ArrayList<VotesEntity> votesList;

	public int getContestantNumber() {
		return contestantNumber;
	}

	public void setContestantNumber(int contestantNumber) {
		this.contestantNumber = contestantNumber;
	}

	public String getContestantName() {
		return contestantName;
	}

	public void setContestantName(String contestantName) {
		this.contestantName = contestantName;
	}

	public ArrayList<VotesEntity> getVotesList() {
		return votesList;
	}

	public void setVotesList(ArrayList<VotesEntity> votesList) {
		this.votesList = votesList;
	}

	@Override
	public String toString() {
		return "ContestantsEntity{" +
			(contestantNumber != 0 ? "contestantNumber=" + contestantNumber + "," : "") +
			(contestantName != null ? " contestantName=" + contestantName + "," : "") +
			(votesList != null ? " votesList=" + votesList + "," : "") +
			"}";
	}

}