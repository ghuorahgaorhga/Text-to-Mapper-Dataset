package com.network2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PersonEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String name;

	private int age;

	private String city;

	private String gender;

	private String job;

	private PersonfriendEntity personfriendEntity;

	private ArrayList<PersonfriendEntity> personfriendList;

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

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public PersonfriendEntity getPersonfriendEntity() {
		return personfriendEntity;
	}

	public void setPersonfriendEntity(PersonfriendEntity personfriendEntity) {
		this.personfriendEntity = personfriendEntity;
	}

	public ArrayList<PersonfriendEntity> getPersonfriendList() {
		return personfriendList;
	}

	public void setPersonfriendList(ArrayList<PersonfriendEntity> personfriendList) {
		this.personfriendList = personfriendList;
	}

	@Override
	public String toString() {
		return "PersonEntity{" +
			(name != null ? " name=" + name + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(job != null ? " job=" + job + "," : "") +
			(personfriendEntity != null ? " personfriendEntity=" + personfriendEntity + "," : "") +
			(personfriendList != null ? " personfriendList=" + personfriendList + "," : "") +
			"}";
	}

}