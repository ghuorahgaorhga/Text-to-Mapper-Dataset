package com.musical.entity;

import com.singer.entity.SongEntity;

import java.io.Serializable;

import java.util.ArrayList;

public class ActorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int actorId;

	private String name;

	private int musicalId;

	private String character;

	private String duration;

	private int age;

	private MusicalEntity musicalEntity;

	public int getActorId() {
		return actorId;
	}

	public void setActorId(int actorId) {
		this.actorId = actorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMusicalId() {
		return musicalId;
	}

	public void setMusicalId(int musicalId) {
		this.musicalId = musicalId;
	}

	public String getCharacter() {
		return character;
	}

	public void setCharacter(String character) {
		this.character = character;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public MusicalEntity getMusicalEntity() {
		return musicalEntity;
	}

	public void setMusicalEntity(MusicalEntity musicalEntity) {
		this.musicalEntity = musicalEntity;
	}

	@Override
	public String toString() {
		return "ActorEntity{" +
			(actorId != 0 ? "actorId=" + actorId + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(musicalId != 0 ? "musicalId=" + musicalId + "," : "") +
			(character != null ? " character=" + character + "," : "") +
			(duration != null ? " duration=" + duration + "," : "") +
			(age != 0 ? "age=" + age + "," : "") +
			(musicalEntity != null ? " musicalEntity=" + musicalEntity : "") +
			"}";
	}

}