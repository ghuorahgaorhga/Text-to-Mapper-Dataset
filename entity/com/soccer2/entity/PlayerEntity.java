package com.soccer2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PlayerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private Double pID;

	private String pName;

	private String yCard;

	private Double hS;

	private ArrayList<TryoutEntity> tryoutList;

	public Double getPID() {
		return pID;
	}

	public void setPID(Double pID) {
		this.pID = pID;
	}

	public String getPName() {
		return pName;
	}

	public void setPName(String pName) {
		this.pName = pName;
	}

	public String getYCard() {
		return yCard;
	}

	public void setYCard(String yCard) {
		this.yCard = yCard;
	}

	public Double getHS() {
		return hS;
	}

	public void setHS(Double hS) {
		this.hS = hS;
	}

	public ArrayList<TryoutEntity> getTryoutList() {
		return tryoutList;
	}

	public void setTryoutList(ArrayList<TryoutEntity> tryoutList) {
		this.tryoutList = tryoutList;
	}

	@Override
	public String toString() {
		return "PlayerEntity{" +
			(pID != null ? " pID=" + pID + "," : "") +
			(pName != null ? " pName=" + pName + "," : "") +
			(yCard != null ? " yCard=" + yCard + "," : "") +
			(hS != null ? " hS=" + hS + "," : "") +
			(tryoutList != null ? " tryoutList=" + tryoutList + "," : "") +
			"}";
	}

}