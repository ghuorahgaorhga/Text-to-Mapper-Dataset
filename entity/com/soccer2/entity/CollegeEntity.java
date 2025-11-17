package com.soccer2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CollegeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String cName;

	private String state;

	private Double enr;

	private ArrayList<TryoutEntity> tryoutList;

	public String getCName() {
		return cName;
	}

	public void setCName(String cName) {
		this.cName = cName;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Double getEnr() {
		return enr;
	}

	public void setEnr(Double enr) {
		this.enr = enr;
	}

	public ArrayList<TryoutEntity> getTryoutList() {
		return tryoutList;
	}

	public void setTryoutList(ArrayList<TryoutEntity> tryoutList) {
		this.tryoutList = tryoutList;
	}

	@Override
	public String toString() {
		return "CollegeEntity{" +
			(cName != null ? " cName=" + cName + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(enr != null ? " enr=" + enr + "," : "") +
			(tryoutList != null ? " tryoutList=" + tryoutList + "," : "") +
			"}";
	}

}