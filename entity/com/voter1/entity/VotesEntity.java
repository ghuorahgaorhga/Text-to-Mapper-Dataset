package com.voter1.entity;

import java.io.Serializable;

public class VotesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int voteId;

	private int phoneNumber;

	private String state;

	private int contestantNumber;

	private String created;

	private ContestantsEntity contestantsEntity;

	private AreaCodeStateEntity areaCodeStateEntity;

	public int getVoteId() {
		return voteId;
	}

	public void setVoteId(int voteId) {
		this.voteId = voteId;
	}

	public int getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(int phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public int getContestantNumber() {
		return contestantNumber;
	}

	public void setContestantNumber(int contestantNumber) {
		this.contestantNumber = contestantNumber;
	}

	public String getCreated() {
		return created;
	}

	public void setCreated(String created) {
		this.created = created;
	}

	public ContestantsEntity getContestantsEntity() {
		return contestantsEntity;
	}

	public void setContestantsEntity(ContestantsEntity contestantsEntity) {
		this.contestantsEntity = contestantsEntity;
	}

	public AreaCodeStateEntity getAreaCodeStateEntity() {
		return areaCodeStateEntity;
	}

	public void setAreaCodeStateEntity(AreaCodeStateEntity areaCodeStateEntity) {
		this.areaCodeStateEntity = areaCodeStateEntity;
	}

	@Override
	public String toString() {
		return "VotesEntity{" +
			(voteId != 0 ? "voteId=" + voteId + "," : "") +
			(phoneNumber != 0 ? "phoneNumber=" + phoneNumber + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(contestantNumber != 0 ? "contestantNumber=" + contestantNumber + "," : "") +
			(created != null ? " created=" + created + "," : "") +
			(contestantsEntity != null ? " contestantsEntity=" + contestantsEntity + "," : "") +
			(areaCodeStateEntity != null ? " areaCodeStateEntity=" + areaCodeStateEntity + "," : "") +
			"}";
	}

}