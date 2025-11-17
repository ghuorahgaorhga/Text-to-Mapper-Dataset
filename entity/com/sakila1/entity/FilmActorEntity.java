package com.sakila1.entity;

import java.io.Serializable;

public class FilmActorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int actorId;

	private int filmId;

	private String lastUpdate;

	private FilmEntity filmEntity;

	private ActorEntity actorEntity;

	public int getActorId() {
		return actorId;
	}

	public void setActorId(int actorId) {
		this.actorId = actorId;
	}

	public int getFilmId() {
		return filmId;
	}

	public void setFilmId(int filmId) {
		this.filmId = filmId;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public FilmEntity getFilmEntity() {
		return filmEntity;
	}

	public void setFilmEntity(FilmEntity filmEntity) {
		this.filmEntity = filmEntity;
	}

	public ActorEntity getActorEntity() {
		return actorEntity;
	}

	public void setActorEntity(ActorEntity actorEntity) {
		this.actorEntity = actorEntity;
	}

	@Override
	public String toString() {
		return "FilmActorEntity{" +
			(actorId != 0 ? "actorId=" + actorId + "," : "") +
			(filmId != 0 ? "filmId=" + filmId + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(filmEntity != null ? " filmEntity=" + filmEntity + "," : "") +
			(actorEntity != null ? " actorEntity=" + actorEntity + "," : "") +
			"}";
	}

}