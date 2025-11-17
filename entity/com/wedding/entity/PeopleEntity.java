package com.wedding.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private String name;

	private String country;

	private String isMale;

	private int age;

	private WeddingEntity weddingEntity;

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getIsMale() {
		return isMale;
	}

	public void setIsMale(String isMale) {
		this.isMale = isMale;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public WeddingEntity getWeddingEntity() {
		return weddingEntity;
	}

	public void setWeddingEntity(WeddingEntity weddingEntity) {
		this.weddingEntity = weddingEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(isMale != null ? " isMale=" + isMale + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(weddingEntity != null ? " weddingEntity=" + weddingEntity + "," : "") +
			"}";
	}

}