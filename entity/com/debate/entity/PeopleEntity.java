package com.debate.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private String district;

	private String name;

	private String party;

	private int age;

	private ArrayList<DebatePeopleEntity> debatePeopleList;

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public ArrayList<DebatePeopleEntity> getDebatePeopleList() {
		return debatePeopleList;
	}

	public void setDebatePeopleList(ArrayList<DebatePeopleEntity> debatePeopleList) {
		this.debatePeopleList = debatePeopleList;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(district != null ? " district=" + district + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(party != null ? " party=" + party + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(debatePeopleList != null ? " debatePeopleList=" + debatePeopleList + "," : "") +
			"}";
	}

}