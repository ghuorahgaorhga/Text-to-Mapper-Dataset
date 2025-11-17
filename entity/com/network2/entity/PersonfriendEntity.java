package com.network2.entity;

import java.io.Serializable;

public class PersonfriendEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String name;

	private String friend;

	private int year;

	private PersonEntity personEntity;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFriend() {
		return friend;
	}

	public void setFriend(String friend) {
		this.friend = friend;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public PersonEntity getPersonEntity() {
		return personEntity;
	}

	public void setPersonEntity(PersonEntity personEntity) {
		this.personEntity = personEntity;
	}

	@Override
	public String toString() {
		return "PersonfriendEntity{" +
			(name != null ? " name=" + name + "," : "") +
			(friend != null ? " friend=" + friend + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(personEntity != null ? " personEntity=" + personEntity + "," : "") +
			"}";
	}

}