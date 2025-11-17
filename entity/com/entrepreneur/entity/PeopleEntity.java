package com.entrepreneur.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private String name;

	private Double height;

	private Double weight;

	private String dateOfBirth;

	private EntrepreneurEntity entrepreneurEntity;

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

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public EntrepreneurEntity getEntrepreneurEntity() {
		return entrepreneurEntity;
	}

	public void setEntrepreneurEntity(EntrepreneurEntity entrepreneurEntity) {
		this.entrepreneurEntity = entrepreneurEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(weight != null ? " weight=" + weight + "," : "") +
			(dateOfBirth != null ? " dateOfBirth=" + dateOfBirth + "," : "") +
			(entrepreneurEntity != null ? " entrepreneurEntity=" + entrepreneurEntity + "," : "") +
			"}";
	}

}