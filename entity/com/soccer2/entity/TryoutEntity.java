package com.soccer2.entity;

import java.io.Serializable;

public class TryoutEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double pID;

	private String cName;

	private String pPos;

	private String decision;

	private CollegeEntity collegeEntity;

	private PlayerEntity playerEntity;

	public Double getPID() {
		return pID;
	}

	public void setPID(Double pID) {
		this.pID = pID;
	}

	public String getCName() {
		return cName;
	}

	public void setCName(String cName) {
		this.cName = cName;
	}

	public String getPPos() {
		return pPos;
	}

	public void setPPos(String pPos) {
		this.pPos = pPos;
	}

	public String getDecision() {
		return decision;
	}

	public void setDecision(String decision) {
		this.decision = decision;
	}

	public CollegeEntity getCollegeEntity() {
		return collegeEntity;
	}

	public void setCollegeEntity(CollegeEntity collegeEntity) {
		this.collegeEntity = collegeEntity;
	}

	public PlayerEntity getPlayerEntity() {
		return playerEntity;
	}

	public void setPlayerEntity(PlayerEntity playerEntity) {
		this.playerEntity = playerEntity;
	}

	@Override
	public String toString() {
		return "TryoutEntity{" +
			(pID != null ? " pID=" + pID + "," : "") +
			(cName != null ? " cName=" + cName + "," : "") +
			(pPos != null ? " pPos=" + pPos + "," : "") +
			(decision != null ? " decision=" + decision + "," : "") +
			(collegeEntity != null ? " collegeEntity=" + collegeEntity + "," : "") +
			(playerEntity != null ? " playerEntity=" + playerEntity + "," : "") +
			"}";
	}

}