package com.bodybuilder.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private String name;

	private Double height;

	private Double weight;

	private String birthDate;

	private String birthPlace;

	private BodyBuilderEntity bodyBuilderEntity;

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

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getBirthPlace() {
		return birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public BodyBuilderEntity getBodyBuilderEntity() {
		return bodyBuilderEntity;
	}

	public void setBodyBuilderEntity(BodyBuilderEntity bodyBuilderEntity) {
		this.bodyBuilderEntity = bodyBuilderEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(weight != null ? " weight=" + weight + "," : "") +
			(birthDate != null ? " birthDate=" + birthDate + "," : "") +
			(birthPlace != null ? " birthPlace=" + birthPlace + "," : "") +
			(bodyBuilderEntity != null ? " bodyBuilderEntity=" + bodyBuilderEntity + "," : "") +
			"}";
	}

}