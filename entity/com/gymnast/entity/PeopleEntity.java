package com.gymnast.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private String name;

	private Double age;

	private Double height;

	private String hometown;

	private GymnastEntity gymnastEntity;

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

	public Double getAge() {
		return age;
	}

	public void setAge(Double age) {
		this.age = age;
	}

	public Double getHeight() {
		return height;
	}

	public void setHeight(Double height) {
		this.height = height;
	}

	public String getHometown() {
		return hometown;
	}

	public void setHometown(String hometown) {
		this.hometown = hometown;
	}

	public GymnastEntity getGymnastEntity() {
		return gymnastEntity;
	}

	public void setGymnastEntity(GymnastEntity gymnastEntity) {
		this.gymnastEntity = gymnastEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != null ? " age=" + age + "," : "") +
			(height != null ? " height=" + height + "," : "") +
			(hometown != null ? " hometown=" + hometown + "," : "") +
			(gymnastEntity != null ? " gymnastEntity=" + gymnastEntity + "," : "") +
			"}";
	}

}