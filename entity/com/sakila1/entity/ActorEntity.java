package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ActorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int actorId;

	private String firstName;

	private String lastName;

	private String lastUpdate;

	private ArrayList<FilmActorEntity> filmActorList;

	public int getActorId() {
		return actorId;
	}

	public void setActorId(int actorId) {
		this.actorId = actorId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public ArrayList<FilmActorEntity> getFilmActorList() {
		return filmActorList;
	}

	public void setFilmActorList(ArrayList<FilmActorEntity> filmActorList) {
		this.filmActorList = filmActorList;
	}

	@Override
	public String toString() {
		return "ActorEntity{" +
			(actorId != 0 ? "actorId=" + actorId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(filmActorList != null ? " filmActorList=" + filmActorList + "," : "") +
			"}";
	}

}