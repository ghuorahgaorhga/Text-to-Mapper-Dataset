package com.geo.entity;

import java.io.Serializable;

public class RiverEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String riverName;

	private int length;

	private String countryName;

	private String traverse;

	private StateEntity stateEntity;

	public String getRiverName() {
		return riverName;
	}

	public void setRiverName(String riverName) {
		this.riverName = riverName;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	public String getTraverse() {
		return traverse;
	}

	public void setTraverse(String traverse) {
		this.traverse = traverse;
	}

	public StateEntity getStateEntity() {
		return stateEntity;
	}

	public void setStateEntity(StateEntity stateEntity) {
		this.stateEntity = stateEntity;
	}

	@Override
	public String toString() {
		return "RiverEntity{" +
			(riverName != null ? " riverName=" + riverName + "," : "") +
			(length != 0 ? "length=" + length + "," : "") +
			(countryName != null ? " countryName=" + countryName + "," : "") +
			(traverse != null ? " traverse=" + traverse + "," : "") +
			(stateEntity != null ? " stateEntity=" + stateEntity + "," : "") +
			"}";
	}

}