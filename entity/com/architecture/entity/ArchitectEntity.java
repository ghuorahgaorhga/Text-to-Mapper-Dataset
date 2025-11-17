package com.architecture.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ArchitectEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String id;

	private String name;

	private String nationality;

	private String gender;

	private ArrayList<BridgeEntity> bridgeList;

	private ArrayList<MillEntity> millList;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public ArrayList<BridgeEntity> getBridgeList() {
		return bridgeList;
	}

	public void setBridgeList(ArrayList<BridgeEntity> bridgeList) {
		this.bridgeList = bridgeList;
	}

	public ArrayList<MillEntity> getMillList() {
		return millList;
	}

	public void setMillList(ArrayList<MillEntity> millList) {
		this.millList = millList;
	}

	@Override
	public String toString() {
		return "ArchitectEntity{" +
			(id != null ? " id=" + id + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(bridgeList != null ? " bridgeList=" + bridgeList + "," : "") +
			(millList != null ? " millList=" + millList + "," : "") +
			"}";
	}

}