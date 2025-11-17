package com.orchestra.entity;

import java.io.Serializable;

public class ConductorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int conductorId;

	private String name;

	private int age;

	private String nationality;

	private int yearOfWork;

	private OrchestraEntity orchestraEntity;

	public int getConductorId() {
		return conductorId;
	}

	public void setConductorId(int conductorId) {
		this.conductorId = conductorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public int getYearOfWork() {
		return yearOfWork;
	}

	public void setYearOfWork(int yearOfWork) {
		this.yearOfWork = yearOfWork;
	}

	public OrchestraEntity getOrchestraEntity() {
		return orchestraEntity;
	}

	public void setOrchestraEntity(OrchestraEntity orchestraEntity) {
		this.orchestraEntity = orchestraEntity;
	}

	@Override
	public String toString() {
		return "ConductorEntity{" +
			(conductorId != 0 ? "conductorId=" + conductorId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(yearOfWork != 0 ? "yearOfWork=" + yearOfWork + "," : "") +
			(orchestraEntity != null ? " orchestraEntity=" + orchestraEntity + "," : "") +
			"}";
	}

}