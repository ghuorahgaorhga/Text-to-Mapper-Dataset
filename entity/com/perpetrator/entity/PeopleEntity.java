package com.perpetrator.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private String name;

	private Double height;

	private Double weight;

	private String hometown;

	private PerpetratorEntity perpetratorEntity;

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

	public String getHometown() {
		return hometown;
	}

	public void setHometown(String hometown) {
		this.hometown = hometown;
	}

	public PerpetratorEntity getPerpetratorEntity() {
		return perpetratorEntity;
	}

	public void setPerpetratorEntity(PerpetratorEntity perpetratorEntity) {
		this.perpetratorEntity = perpetratorEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(weight != null ? " weight=" + weight + "," : "") +
			(hometown != null ? " hometown=" + hometown + "," : "") +
			(perpetratorEntity != null ? " perpetratorEntity=" + perpetratorEntity + "," : "") +
			"}";
	}

}