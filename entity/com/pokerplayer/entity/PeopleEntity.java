package com.pokerplayer.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private String nationality;

	private String name;

	private String birthDate;

	private Double height;

	private PokerPlayerEntity pokerPlayerEntity;

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public PokerPlayerEntity getPokerPlayerEntity() {
		return pokerPlayerEntity;
	}

	public void setPokerPlayerEntity(PokerPlayerEntity pokerPlayerEntity) {
		this.pokerPlayerEntity = pokerPlayerEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(birthDate != null ? " birthDate=" + birthDate + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(pokerPlayerEntity != null ? " pokerPlayerEntity=" + pokerPlayerEntity + "," : "") +
			"}";
	}

}