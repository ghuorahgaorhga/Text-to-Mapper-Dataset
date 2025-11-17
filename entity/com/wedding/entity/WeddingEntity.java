package com.wedding.entity;

import java.io.Serializable;

public class WeddingEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int churchId;

	private int maleId;

	private int femaleId;

	private int year;

	private PeopleEntity malePeopleEntity;

	private PeopleEntity femalePeopleEntity;

	private ChurchEntity churchEntity;

	public int getChurchId() {
		return churchId;
	}

	public void setChurchId(int churchId) {
		this.churchId = churchId;
	}

	public int getMaleId() {
		return maleId;
	}

	public void setMaleId(int maleId) {
		this.maleId = maleId;
	}

	public int getFemaleId() {
		return femaleId;
	}

	public void setFemaleId(int femaleId) {
		this.femaleId = femaleId;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public PeopleEntity getMalePeopleEntity() {
		return malePeopleEntity;
	}

	public void setMalePeopleEntity(PeopleEntity malePeopleEntity) {
		this.malePeopleEntity = malePeopleEntity;
	}

	public PeopleEntity getFemalePeopleEntity() {
		return femalePeopleEntity;
	}

	public void setFemalePeopleEntity(PeopleEntity femalePeopleEntity) {
		this.femalePeopleEntity = femalePeopleEntity;
	}

	public ChurchEntity getChurchEntity() {
		return churchEntity;
	}

	public void setChurchEntity(ChurchEntity churchEntity) {
		this.churchEntity = churchEntity;
	}

	@Override
	public String toString() {
		return "WeddingEntity{" +
			(churchId != 0 ? "churchId=" + churchId + "," : "") +
			(maleId != 0 ? "maleId=" + maleId + "," : "") +
			(femaleId != 0 ? "femaleId=" + femaleId + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(malePeopleEntity != null ? "malePeopleEntity=" + malePeopleEntity + "," : "") +
			(femalePeopleEntity != null ? "femalePeopleEntity=" + femalePeopleEntity : "") +
			(churchEntity != null ? " churchEntity=" + churchEntity + "," : "") +
			"}";
	}

}