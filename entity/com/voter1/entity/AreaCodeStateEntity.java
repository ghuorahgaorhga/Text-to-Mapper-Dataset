package com.voter1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AreaCodeStateEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int areaCode;

	private String state;

	private ArrayList<VotesEntity> votesList;

	public int getAreaCode() {
		return areaCode;
	}

	public void setAreaCode(int areaCode) {
		this.areaCode = areaCode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public ArrayList<VotesEntity> getVotesList() {
		return votesList;
	}

	public void setVotesList(ArrayList<VotesEntity> votesList) {
		this.votesList = votesList;
	}

	@Override
	public String toString() {
		return "AreaCodeStateEntity{" +
			(areaCode != 0 ? "areaCode=" + areaCode + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(votesList != null ? " votesList=" + votesList + "," : "") +
			"}";
	}

}