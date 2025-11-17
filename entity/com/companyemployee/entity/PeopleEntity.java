package com.companyemployee.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int peopleId;

	private int age;

	private String name;

	private String nationality;

	private String graduationCollege;

	private EmploymentEntity employmentEntity;

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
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

	public String getGraduationCollege() {
		return graduationCollege;
	}

	public void setGraduationCollege(String graduationCollege) {
		this.graduationCollege = graduationCollege;
	}

	public EmploymentEntity getEmploymentEntity() {
		return employmentEntity;
	}

	public void setEmploymentEntity(EmploymentEntity employmentEntity) {
		this.employmentEntity = employmentEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(nationality != null ? " nationality=" + nationality + "," : "") +
			(graduationCollege != null ? " graduationCollege=" + graduationCollege + "," : "") +
			(employmentEntity != null ? " employmentEntity=" + employmentEntity + "," : "") +
			"}";
	}

}